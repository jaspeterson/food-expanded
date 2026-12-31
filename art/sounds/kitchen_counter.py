"""One board stroke or palm press per action."""
from cooking import render


def counter(s, event, take):
    u = s.u
    if event.endswith('.cut'):
        s.air(0, .082, .44, 1100, 6200, .004, .73)
        s.grains(.005, .057, 16, .39)
        t = u(.046, .086)
        s.tap(t, u(310, 395), .74, .129)
        s.tone(t, .079, 1590, .11)
    else:
        s.air(0, .33, 1.39, 60, 620, u(.025, .052), .76)
        s.tone(.011, .236, u(105, 137), .15, .58, 3, .038)
        s.air(.116, u(.145, .24), .19, 350, 1720, .061, .58, u(12, 27))


if __name__ == '__main__':
    render({'kitchen_counter.cut': (.29, 5), 'kitchen_counter.knead': (.215, 4)}, counter)
