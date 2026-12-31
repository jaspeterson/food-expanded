"""Soft nasal contact calls and unvoiced alarm snorts."""
from math import cos, exp, sin, tau

from cooking import RATE, render
from duck import step


def bleat(s, length, hz, shape, young, fading):
    """Feed a leaky, irregular glottal pulse through three nasal resonances."""
    phase = jitter = pressure = 0
    size = (1.73 if young else 1) * s.u(.93, 1.08)
    bands = [(465, 98, .58), (895, 171, .34), (1780, 244, .21)]
    poles = [(2*exp(-3.14*b/RATE)*cos(tau*f*size/RATE),
              exp(-tau*b/RATE), a*tau*f*size/RATE) for f, b, a in bands]
    history = [[0., 0.] for _ in bands]
    for j, i in enumerate(s.span(.018, length)):
        t = j/RATE
        x = t/length
        k = min(int(x*4), 3)
        pitch = shape[k]+(shape[k+1]-shape[k])*(x*4-k)
        jitter = .986*jitter + s.u(-.003, .003)
        phase += hz*pitch*(1+jitter+.027*sin(45*t+sin(31*t)))/RATE
        if phase >= 1:
            phase -= 1
            pressure = s.u(.72, 1.15)
        pulse = pressure*sin(tau*(phase/.61)) if phase < .61 else 0
        env = min(1, x*9, (1-x)*3.8)
        pulse = pulse*env + s.u(-.21, .21)
        voice = 0
        for state, (c, d, gain) in zip(history, poles):
            v = pulse + c*state[0] - d*state[1]
            state[1], state[0] = state[0], v
            voice += v*gain
        s.samples[i] += .034*voice*env*(exp(-2.5*x) if fading else 1)



def deer(s, event, take):
    animal, action = event.split('.')
    u = s.u
    if action == 'graze':
        s.air(0, .33, .68, 440, 3580, .027, .67)
        s.grains(.03, .23, 34, .41)
        for t in (.58, 1.13, 1.74, 2.24):
            t += u(-.078, .084)
            s.grains(t, .125, 16, .25, 2540)
            s.air(t, u(.185, .264), .54, 160, 1300, .041, .7)
    elif action == 'alarm':
        s.air(0, u(.299, .385), 1.1, 390, 2320, .006, .97, u(31, 46))
        s.tone(.006, .245, u(910, 1170), .115, .41, 4, .014)
        s.air(.005, .24, .43, 2100, 5000, .015, .92)
        s.tone(.004, .174, u(265, 350), .19, .51)
    elif action == 'step':
        step(s, 163, True)
        s.tap(u(.019, .033), u(214, 243), .18, .073)
    else:
        young = animal == 'fawn'
        hz = u(420, 530) if young else u(148, 196)
        shape = [.81, 1.01, 1, 1.07, 1.32] if young else [.75, 1.1, 1, .95, .7]
        length = u(.37, .59) if young else u(.49, .76)
        if action == 'hurt':
            length = u(.17, .265)
            shape = [1.08, 1.62, 1.32, 1.22, .93]
        if action == 'death':
            shape = [1, 1.06, .85, .65, .55]
        s.air(0, length+.073, .43, 220, 1870, .027, .69)
        bleat(s, length, hz, shape, young, action == 'death')


if __name__ == '__main__':
    render({'deer.ambient': (.16, 4), 'deer.alarm': (.27, 3), 'deer.graze': (.119, 3),
            'deer.hurt': (.27, 3), 'deer.death': (.17, 3), 'deer.step': (.083, 5),
            'fawn.ambient': (.097, 4), 'fawn.hurt': (.17, 3), 'fawn.death': (.125, 3)}, deer)
