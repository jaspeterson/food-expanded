"""Soup gestures. The lid trembles only at a rolling boil."""
from cooking import render


def pot(s, event, take):
    u = s.u
    action = event.split('.')[1]
    if action == 'add':
        s.drop(0, u(136, 178), .7, .16)
        s.splash(.03, .095, 6, 385, .13)
        s.air(0, .24, .56, 110, 1350, .009, .93)
    elif action in ('simmer', 'boil'):
        fast = action == 'boil'
        length = .98 if fast else 2.77
        s.air(0, length, .65 if fast else .41, 140, 1560, .038, .17, u(4, 9))
        s.splash(.018, length-.18, 71 if fast else 22, 320 if fast else 204, .24)
        if fast:
            for _ in range(5):
                s.tap(u(.1, .83), u(431, 485), .11, .103, True)
        else:
            for _ in range(4):
                s.drop(u(.16, 2.3), u(120, 195), .34, .15)
    elif action == 'stir':
        s.air(0, .77, .72, 110, 1320, .045, .46, 1.53)
        s.splash(.015, .58, 15, 295, .13)
        for t in (u(.078, .14), u(.48, .63)):
            s.tap(t, 315, .39)
            s.tap(t+.003, 520, .105, .207, True)
    elif action == 'done':
        s.drop(0, u(118, 150), .57, .235)
        s.air(.09, .62, .29, 660, 4300, u(.08, .135), .75)
    elif action == 'serve':
        s.drop(0, u(176, 212), .28)
        s.air(.06, .55, .38, 230, 2310, .09, .52)
        s.splash(.08, .39, 34, 470, .155)
        s.tap(u(.52, .6), 710, .16, .157, True)


if __name__ == '__main__':
    render({'stockpot.'+k: (v, 3) for k, v in
            dict(add=.26, simmer=.084, boil=.25, stir=.31, done=.31, serve=.26).items()}, pot)
