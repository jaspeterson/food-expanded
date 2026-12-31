"""Reedy pond calls, plus shared animal voice and footstep synthesis."""
from math import exp, sin, tau

from cooking import RATE, render


def call(s, at, length, contour, harmonics, level=1, rough=.03, trill=0, fade=False):
    """Move a voiced, breathy source through pitch knots with slight cycle jitter."""
    phase = jitter = 0.
    speed = s.u(.94, 1.06)
    tremolo = s.u(7, 13)
    for j, i in enumerate(s.span(at, length)):
        t = j/RATE
        x = t/length
        f = x*(len(contour)-1)
        k = int(f)
        hz = contour[k]+(f-k)*(contour[k+1]-contour[k])
        jitter = .974*jitter + s.u(-rough, rough)
        phase += tau/RATE * hz * speed * (1+.015*sin(tau*tremolo*t)+jitter)
        env = min(1, x*6, (1-x)*3)**1.4
        if fade:
            env *= exp(-2.6*x)
        if trill:
            env *= .63+.37*sin(tau*trill*t+.9*sin(t*29))
        color = sum(a*sin(phase*(h+1)+h*.43) for h, a in enumerate(harmonics))
        s.samples[i] += level*env*color*(.88+.12*sin(phase*.49))
    s.air(at, length, level*(.09+rough*6), 550, 3900, min(.016, length*.11), .68)


def peep(s, event, take, hz, wobble=0):
    hurt = event.endswith('hurt')
    fade = event.endswith('death')
    n = 2 if not hurt and not fade and take%2 == 0 else 1
    t = 0
    for _ in range(n):
        length = .36 if fade else s.u(.101, .184)
        shape = [.93, 1.04, .81, .56] if fade else [.83, 1.32 if hurt else 1.14, 1.19, .94]
        call(s, t, length, [hz*x for x in shape], [1, .115, .053],
             rough=.003, trill=wobble, fade=fade)
        t += length+s.u(.031, .1)


def step(s, hz, leaves):
    s.air(0, s.u(.093, .14), .58, 140, 1720, .006, .95)
    s.tap(s.u(.004, .021), s.u(.85, 1.12)*hz, .32, .071)
    if leaves:
        s.grains(.004, .116, s.rng.randint(9, 18), .38)
    else:
        s.air(.021, .087, .46, 520, 2520, .002, .86)


def duck(s, event, take):
    animal, action = event.split('.')
    if animal == 'duckling':
        peep(s, event, take, 2140)
    elif action == 'step':
        step(s, 226, False)
    elif action == 'dabble':
        s.drop(0, s.u(185, 275), .54, .147)
        s.air(0, .24, .64, 130, 1600, .016, .91)
        s.splash(.11, .42, 7, 380, .22)
    else:
        t = 0
        if action == 'lay_egg':
            s.drop(0, s.u(412, 490), .68, .14)
            t = .16
        reed = [.26, .34, .69, .81, .51, .28, .16, .09]
        if action == 'hurt' or (action == 'ambient' and take == 1):
            hz = 344 if action == 'hurt' else 282
            call(s, t, s.u(.265, .345), [hz*.71, hz*1.2, hz, hz*.85, hz*.59],
                 reed, rough=.025, trill=31)
        elif action == 'death':
            call(s, 0, s.u(.48, .63), [225, 264, 211, 153, 130], reed, rough=.031, fade=True)
        else:
            # Short bill movements colour the closed-mouth calls. Vary the
            # spacing and let the last syllable settle into the breath.
            count = 1 + take%3
            for j in range(count):
                length = s.u(.097, .165)
                hz = s.u(221, 292) * (1-.087*j)
                s.air(t, length+.039, .36, 360, 2100, .015, .8)
                call(s, t+.006, length, [hz*.72, hz*1.15, hz, hz*.73],
                     [.23, .42, .57, .34, .19, .115, .064],
                     level=s.u(.28, .43)*(1-.16*j), rough=.024, trill=s.u(16, 26))
                t += length+s.u(.044, .085)


if __name__ == '__main__':
    render({'duck.ambient': (.126, 5), 'duck.step': (.066, 5), 'duck.hurt': (.32, 3),
            'duck.death': (.22, 3), 'duck.lay_egg': (.195, 3), 'duck.dabble': (.19, 3),
            'duckling.ambient': (.059, 4), 'duckling.hurt': (.16, 3),
            'duckling.death': (.108, 3)}, duck)
