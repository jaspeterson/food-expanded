"""Wooden frame, twine, shallow water and wet catch."""
from cooking import render


def trap(s, event, take):
    u = s.u
    if event.endswith('.bait'):
        s.air(0, .139, .36, 630, 3200, .021, .74)
        s.drop(u(.063, .105), u(232, 306), .51, .149)
    elif event.endswith('.catch'):
        s.air(0, .45, .84, 290, 2940, .033, .84)
        s.splash(.01, .265, 24, 537, .16)
        for t in (u(.073, .129), u(.18, .22), u(.286, .34)):
            s.tap(t, u(230, 371), u(.3, .45), .156)
    else:
        s.tap(0, u(172, 229), .47)
        s.air(.034, .648, .65, 210, 2760, .092, .82)
        s.splash(.082, .586, 55, 534, .158)
        for t in (.49, .61, .754):
            s.drop(t, u(230, 355), .31)
            s.tap(t+.011, u(363, 458), .17, .092)


if __name__ == '__main__':
    render({'crab_trap.bait': (.19, 3), 'crab_trap.catch': (.27, 2),
            'crab_trap.take': (.29, 3)}, trap)
