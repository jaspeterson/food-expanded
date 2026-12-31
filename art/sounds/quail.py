"""Liquid contact calls, tiny chicks, and a retreating rush of wing strokes."""
from cooking import render
from duck import call, peep, step


def quail(s, event, take):
    animal, action = event.split('.')
    u = s.u
    if animal == 'quail_chick':
        peep(s, event, take, 2890)
    elif action == 'step':
        step(s, 544, True)
    elif action == 'flush':
        s.grains(0, .135, 18, .15)
        s.air(0, .76, .15, 450, 3100, .004, .98)
        t = 0
        while t < .74:
            level = (1-t)**1.7
            s.air(t, .042, 2.8*level, 64, 490, .006, .87)
            s.tone(t, .055, u(88, 145), .24*level, .53, 3, .006)
            s.air(t+.017, .044, .53*level, 800, 3490, .007, .79)
            t += u(.079, .098)
    elif action in ('ambient', 'lay_egg'):
        t = 0
        if action == 'lay_egg':
            s.drop(0, u(530, 680), .52)
            t = .107
        for i in range(2+take%2):
            hz = u(905, 1170)*(1+.24*(i == 1))
            length = u(.078, .154)
            call(s, t, length, [hz*.78, hz, hz*1.08, hz*.72],
                 [.71, .23, .08], rough=.006, level=u(.38, .68))
            t += length+u(.036, .081)
    else:
        peep(s, event, take, 1375)


if __name__ == '__main__':
    render({'quail.ambient': (.085, 5), 'quail.flush': (.125, 3),
            'quail.hurt': (.2, 3), 'quail.death': (.128, 3), 'quail.step': (.038, 5),
            'quail.lay_egg': (.134, 3), 'quail_chick.ambient': (.043, 4),
            'quail_chick.hurt': (.11, 3), 'quail_chick.death': (.079, 3)}, quail)
