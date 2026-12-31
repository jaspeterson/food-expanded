"""Frying sounds and shared synthesis primitives. Run each script with Python and ffmpeg."""
from array import array
import json
from math import exp, sin, tau, tanh
from pathlib import Path
import random
import subprocess
import sys

RATE = 44100
ROOT = Path(__file__).resolve().parents[2] / 'src/main/resources/assets/pasture_pantry'


class Sound:
    """Layer small physical gestures on a mono timeline, with a repeatable seed per take."""

    def __init__(self, seed):
        self.rng = random.Random(seed)
        self.u = self.rng.uniform
        self.samples = [0.] * (RATE * 3)
        self.end = 0

    def span(self, at, length):
        start = round(RATE * at)
        stop = round(RATE * (at + length))
        assert 0 <= start < stop <= len(self.samples)
        self.end = max(self.end, stop)
        return range(start, stop)

    def tone(self, at, length, hz, amp, bend=1, decay=5, attack=.001):
        """Damped partial with a linear frequency sweep."""
        phase = 0
        for j, i in enumerate(self.span(at, length)):
            x = j / (RATE * length)
            phase += tau * hz * (1 + x * (bend - 1)) / RATE
            self.samples[i] += amp * sin(phase) * exp(-decay*x) * min(1, x*length/attack, (1-x)*15)

    def air(self, at, length, amp, low, high, attack=.01, fall=.4, flutter=0):
        """Band-limited turbulence, with optional flutter in Hz."""
        a, b = (1 - exp(-tau*f/RATE) for f in (low, high))
        dark = light = 0
        for j, i in enumerate(self.span(at, length)):
            noise = self.u(-1, 1)
            dark += a * (noise-dark)
            light += b * (noise-light)
            t = j / RATE
            env = min(1, t/attack, (length-t)/(fall*length))
            if flutter:
                env *= .59 + .41*sin(tau*flutter*t)
            self.samples[i] += amp * env * (light-dark)

    def tap(self, at, hz, amp, length=.13, metal=False):
        modes = (1, 2.71, 4.46, 6.12) if metal else (1, 1.55, 2.19, 3.35)
        for j, ratio in enumerate(modes):
            self.tone(at, length/(1+.32*j), hz*ratio*self.u(.98, 1.02), amp/(1+j)**1.4)
        self.air(at, .022, amp*.62, 350, self.u(1900, 4800), .001, .94)

    def drop(self, at, hz, amp, length=.09):
        self.tone(at, length, hz, amp, self.u(1.65, 2.65), 4, .004)
        self.tone(at, length*.58, hz*2, amp*.24, 1.5)
        self.air(at, .034, amp*.5, 430, 3000, .002, .95)

    def splash(self, at, length, count, hz, level):
        for _ in range(count):
            t = self.u(0, length)
            self.drop(at+t, hz*self.u(.62, 2.14), level*self.u(.23, 1), self.u(.033, .088))

    def grains(self, at, length, count, amp, high=5500):
        for _ in range(count):
            t = self.u(0, length)
            self.air(at+t, self.u(.003, .019), amp*self.u(.16, 1), 460, self.u(1200, high), .0005, .93)

    def save(self, path):
        src = self.samples[:self.end]
        peak = max(map(abs, src))
        # Leave extra codec headroom for dense noise and transient overshoot.
        target = 13200 if path.parent.name in ('skillet', 'grill') else 17400
        pcm = array('h', (int(target*tanh(1.25*x/peak)/tanh(1.25) *
                              min(1, i/29, (len(src)-1-i)/490)) for i, x in enumerate(src)))
        # Keep the last short Vorbis window entirely inside the release.
        if path.parent.name in ('duck', 'duckling', 'turkey', 'poult', 'quail', 'quail_chick'):
            pcm.extend([0] * 640)
        if sys.byteorder != 'little':
            pcm.byteswap()
        path.parent.mkdir(parents=True, exist_ok=True)
        subprocess.run(['ffmpeg', '-v', 'error', '-y', '-f', 's16le', '-ar', str(RATE),
                        '-ac', '1', '-i', '-', '-c:a', 'libvorbis', '-q:a', '4', str(path)],
                       input=pcm.tobytes(), check=True)


def render(events, design):
    """Each event maps to (volume, number of takes). Only replace its sounds list."""
    updates = {}
    for event, (volume, count) in events.items():
        updates[event] = []
        for i in range(1, count+1):
            sound = Sound(f'{event}/{i}')
            design(sound, event, i)
            name = event.replace('.', '/') + str(i)
            sound.save(ROOT / 'sounds' / (name + '.ogg'))
            updates[event].append({'name': 'pasture_pantry:' + name, 'volume': volume})
    path = ROOT / 'sounds.json'
    data = json.loads(path.read_text())
    for event, items in updates.items():
        data[event]['sounds'] = items
    path.write_text(json.dumps(data, indent=2) + '\n')


def cook(s, event, take):
    grill = event.startswith('grill')
    action = event.split('.')[1]
    u = s.u
    if action == 'sizzle':
        # Overlap the next 1.5 s trigger even at +5 percent playback speed.
        s.air(0, 1.68, .54, 750 if grill else 1900, 8700 if grill else 6800, .105, .085)
        s.air(0, 1.68, .22, 170, 1100, .12, .1, u(3, 6))
        s.grains(.06, 1.5, 77 if grill else 200, .42)
        if grill:
            for _ in range(4):
                s.air(u(.08, 1.22), .28, .42, 1500, 7800, .008, .95)
    elif action == 'spit':
        s.air(0, .41, .48, 1600, 7000)
        s.grains(0, .35, 48, .78)
        for t in (0, u(.065, .17), u(.19, .31)):
            s.drop(t, u(720, 1280), .37, .037)
    elif action == 'flare':
        s.drop(0, u(320, 440), .29)
        s.air(.035, .43, 1.7, 90, 1150, u(.035, .09), .77)
        s.air(.058, .38, .4, 2100, 7700, .012, .86)
        s.grains(.07, .26, 12, .32)
    elif action == 'flip':
        if grill:
            s.tap(0, u(870, 1090), .28, .165, True)
            s.tap(u(.065, .11), 820, .23, .15, True)
        else:
            s.air(0, .218, .36, 640, 5300, .031, .57, u(21, 37))
            s.tone(.013, .19, u(740, 910), .061, 1.44, 2, .04)
        t = u(.245, .338)
        s.tap(t, 201 if grill else 146, .48)
        s.air(t, .39, .59, 1200, 7200, .008, .93)
        s.grains(t, .23, 24, .43)
    elif action == 'done':
        s.air(0, u(.38, .53), .7, 1800, 6100, .019, .94)
        s.grains(0, .16, 14, .36)
    elif action == 'pour_oil':
        s.drop(0, u(195, 260), .58, .14)
        s.drop(u(.1, .16), u(160, 215), .5, .13)
        s.splash(.16, .27, 18, 480, .13)
        s.air(.13, .44, .38, 200, 2100, .04, .62)
    elif action == 'butter':
        s.tap(0, u(118, 142), .43)
        s.air(.024, .69, .5, 900, 5400, u(.09, .16), .68)
        s.splash(.055, .47, 39, 950, .085)


if __name__ == '__main__':
    render({'skillet.sizzle': (.058, 4), 'skillet.spit': (.23, 4),
            'skillet.flip': (.32, 3), 'skillet.done': (.15, 3),
            'skillet.pour_oil': (.27, 3), 'skillet.butter': (.24, 3),
            'grill.sizzle': (.055, 4), 'grill.flare': (.21, 4), 'grill.flip': (.3, 3)}, cook)
