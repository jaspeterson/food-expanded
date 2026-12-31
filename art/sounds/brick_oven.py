"""Damped split logs and a small brass oven bell."""
from cooking import RATE, render


def oven(s, event, take):
    u = s.u
    if event.endswith('.add_wood'):
        s.tap(0, u(141, 189), .63, .18)
        s.tap(u(.095, .16), u(210, 280), .39)
        s.grains(.02, .25, 11, .2, 2200)
    elif event.endswith('.light'):
        s.grains(0, .07, 12, .37)
        s.tap(0, u(985, 1180), .1, .05, True)
        s.air(.045, .66, 1.5, 64, 720, u(.07, .15), .84)
        s.air(.1, .67, .27, 900, 3300, .08, .65)
    elif event.endswith('.crackle'):
        s.air(0, 1.41, .89, 80, 670, .09, .16, u(2, 6))
        s.air(0, 1.4, .16, 520, 2400, .08, .14)
        for _ in range(s.rng.randint(3, 8)):
            t = u(.04, 1.17)
            s.grains(t, .08, s.rng.randint(2, 8), u(.12, .47), 3300)
            s.tap(t, u(196, 550), u(.025, .104), .046)
    elif event.endswith('.done'):
        hz = u(608, 622)
        s.tap(0, hz, .34, .84, True)
        s.tone(.001, .88, hz*1.005, .14)
        s.tone(.008, .52, hz*2.016, .084)
    else:
        s.air(0, .85, .65, 120, 1490, .044, .93)
        s.grains(.015, .38, 19, .31, 3400)
        s.tap(u(.14, .34), 133, .11, .15)
    # Two short early reflections in the firebox.
    stop = s.end
    for delay, level in ((.021, .17), (.043, .089)):
        off = round(RATE*delay)
        for i in range(stop-1, -1, -1):
            s.samples[i+off] += level*s.samples[i]
        s.end = stop+off


if __name__ == '__main__':
    render({'brick_oven.add_wood': (.32, 3), 'brick_oven.light': (.26, 3),
            'brick_oven.crackle': (.06, 6), 'brick_oven.done': (.24, 3),
            'brick_oven.go_out': (.17, 3)}, oven)
