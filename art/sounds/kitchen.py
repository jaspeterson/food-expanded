"""Close contact sounds and a pair of rising wooden chimes."""
from cooking import render


def kitchen(s, event, take):
    u = s.u
    if event == 'kitchen.put':
        s.tap(0, u(242, 288), .48, .115)
        s.air(0, .094, .52, 127, 1450, .002, .93)
    elif event == 'kitchen.take':
        s.air(0, .079, .52, 392, 2300, .024, .61)
        s.tap(u(.012, .027), u(398, 460), .34, .071)
    elif event == 'kitchen.perfect':
        t = u(.101, .132)
        for at, hz, length in [(0, 523.25, .32), (t, 784, .457)]:
            s.tone(at, length, hz, .41, 1, 5, .005)
            s.tone(at, length*.48, hz*2.95, .082)
            s.tap(at, hz*.5, .19, .085)
    else:
        s.air(0, .31, .41, 880, 5380, .024, .83, u(12, 24))
        s.grains(.01, .22, 24, .27)
        s.tap(u(.052, .112), u(560, 711), .53, .062)


if __name__ == '__main__':
    render({'kitchen.put': (.175, 4), 'kitchen.take': (.14, 4),
            'kitchen.perfect': (.13, 3), 'crop.pick': (.22, 4)}, kitchen)
