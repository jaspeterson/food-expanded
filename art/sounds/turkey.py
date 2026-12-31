"""Woodland birds. One sustained air column feeds a chain of falling throat pulses."""
from cooking import render
from duck import call, peep, step


def turkey(s, event, take):
    animal, action = event.split('.')
    u = s.u
    if animal == 'poult':
        peep(s, event, take, 1630, 26)
    elif action == 'step':
        step(s, 370, True)
    elif action == 'gobble':
        length = u(1.11, 1.39)
        s.air(0, length, .48, 220, 2180, .013, .65, 17)
        # An opening yelp gives way to two interleaved throat registers.
        call(s, 0, .163, [245, 378, 483, 335, 229], [.35, .57, .43, .29, .18], rough=.014)
        t = .111
        while t < length-.13:
            x = t/length
            hz = (249-110*x)*u(.91, 1.09)
            period = u(.079, .101)+.035*x
            gain = u(.7, 1)*min(1, (1-x)*2.3)
            call(s, t, period*.86, [hz*1.32, hz*.97, hz*.78, hz*.9],
                 [.58, .81, .64, .23, .12], gain, .014)
            call(s, t+period*.42, period*.68, [hz, hz*1.82, hz*1.54, hz],
                 [.36, .53, .36, .19, .11], gain*.88, .019)
            t += period
    else:
        fade = action == 'death'
        purr = action == 'ambient' and take%2 == 0
        hz = 355 if action == 'hurt' else u(164, 222)
        length = .51 if fade else u(.28, .44) if purr else u(.108, .198)
        call(s, 0, length, [hz*.75, hz*1.24, hz, hz*.62],
             [.43, .63, .47, .21, .17], rough=.02, trill=27 if purr else 0, fade=fade)


if __name__ == '__main__':
    render({'turkey.ambient': (.129, 5), 'turkey.gobble': (.34, 3),
            'turkey.step': (.064, 4), 'turkey.hurt': (.29, 3), 'turkey.death': (.21, 3),
            'poult.ambient': (.064, 4), 'poult.hurt': (.15, 3), 'poult.death': (.1, 3)}, turkey)
