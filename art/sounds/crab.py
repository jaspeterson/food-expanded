"""Short shell resonances. Snap impacts match both animated pincers in ART-081."""
from cooking import render

CLOSURES = (.42, .87, 1.34)


def shell(s, at, strength):
    hz = s.u(670, 942)
    s.tap(at, hz, strength, .072)
    s.tone(at, .099, hz*.54, .56*strength, .95, 6)
    s.air(at, .021, strength, 1450, 6700, .0008, .96)


def crab(s, event, take):
    action = event.split('.')[1]
    u = s.u
    if action == 'ambient':
        shell(s, 0, .33)
        shell(s, u(.057, .125), .18)
        s.drop(u(.205, .36), u(480, 660), .18)
    elif action == 'step':
        s.air(0, .107, .41, 420, 3000, .006, .89)
        for _ in range(4):
            s.tap(u(0, .071), u(485, 710), .13, .034)
    elif action == 'snap':
        # A soft leg scuff as it rears, before the first jaw impact.
        s.air(0, .251, .29, 280, 2140, .018, .86)
        for t in CLOSURES:
            shell(s, t, u(.53, .74))
            shell(s, t+u(.009, .021), .28)
    else:
        shell(s, 0, .62)
        shell(s, u(.012, .027), .36)
        if action == 'death':
            for j in range(7):
                shell(s, .106+.059*j+u(-.019, .019), .31*(1-j/7))


if __name__ == '__main__':
    render({'crab.ambient': (.12, 4), 'crab.snap': (.26, 2), 'crab.hurt': (.23, 3),
            'crab.death': (.17, 3), 'crab.step': (.045, 4)}, crab)
