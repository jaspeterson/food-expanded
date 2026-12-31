"""Dry leather, chain, paper and end-grain wood."""
from cooking import render


def work(s, event, take):
    u = s.u
    if event == 'hanging_hook.hang':
        for at in (0, u(.052, .086), u(.121, .175)):
            s.tap(at, u(760, 1180), u(.19, .32), .23, True)
        s.air(.16, .39, .32, 120, 1670, .035, .71, u(19, 31))
        s.tone(.17, .44, u(260, 296), .081, .63, 3, .05)
    elif event == 'hanging_hook.skin':
        s.air(0, u(.34, .419), .77, 624, 4520, .019, .56, u(11, 19))
        s.air(.015, .328, .5, 150, 1070, .031, .47)
    elif event == 'butchers_block.chop':
        s.air(0, .092, .43, 270, 2500, .033, .59)
        t = u(.039, .075)
        s.tap(t, u(107, 135), .89, .312)
        s.tap(t+.003, u(270, 330), .43, .14)
        s.tone(t, .23, 902, .094)
    else:
        s.air(0, .376, .35, 810, 4850, .035, .57, u(12, 25))
        s.tap(u(.235, .31), u(375, 464), .49, .22)


if __name__ == '__main__':
    render({'hanging_hook.hang': (.21, 3), 'hanging_hook.skin': (.175, 4),
            'butchers_block.chop': (.34, 5), 'drying_rack.done': (.25, 3)}, work)
