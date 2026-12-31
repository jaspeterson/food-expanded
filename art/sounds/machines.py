"""Short, overlapping strokes for the three hand-operated machines."""
from cooking import render


def stroke(s, event, take):
    u = s.u
    if event == 'millstone.turn':
        s.air(0, .392, 1.1, 69, 795, .043, .52, u(11, 18))
        s.air(0, .37, .23, 630, 2450, .048, .49)
        s.grains(.011, .301, 54, .27, 3900)
    elif event == 'butter_churn.stroke':
        s.air(0, .305, .96, 120, 1260, .034, .81)
        s.tap(u(.024, .085), u(169, 217), .27, .081)
        s.splash(.02, .18, 10, 216, .098)
    else:
        s.air(0, .35, .68, 90, 1300, .018, .55, u(19, 39))
        for j in range(8):
            t = .009+j*.023+u(0, .009)
            s.tap(t, u(203, 245)+j*17, u(.09, .19), .042)
        s.tone(.135, .25, u(191, 212), .096, .57, 3, .046)


if __name__ == '__main__':
    render({'millstone.turn': (.135, 5), 'butter_churn.stroke': (.15, 5),
            'cheese_press.turn': (.14, 5)}, stroke)
