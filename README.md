<h1 align="center">Twinboot</h1>

<p align="center">
  One Android phone, two systems: run iOS inside an ordinary Android app, with the phone's health first.<br>
  A fork of <a href="https://github.com/tiann/iDroid">iDroid</a> by tiann, maintained by ECOMHUTSY.
</p>

---

> **Status: early development.** There is no Twinboot release yet. To try the idea today, use
> the upstream [iDroid releases](https://github.com/tiann/iDroid/releases). The upstream
> documentation is kept in [docs/UPSTREAM-README.md](docs/UPSTREAM-README.md).

## What Twinboot is

Twinboot builds on iDroid. iDroid runs an unmodified iOS system natively on an Android phone's
arm64 CPU, inside an ordinary app, without root or flashing. A small program, `ikernel`, stands
in for Apple's XNU kernel. Twinboot keeps that core and focuses on three things:

1. **The phone's health comes first.** No feature ships if it makes the phone run hot or
   drains the battery. Every release is measured on a real device for temperature, battery
   drain and memory use before it is published.
2. **Use the hardware the phone has; switch off what it lacks.** Features that need missing
   hardware stay off instead of running in the background.
3. **Free and on-device only.** No paid services and no AI features.

## Roadmap

| Area | Plan |
| --- | --- |
| Refresh rate | Adaptive refresh rate: 120 Hz while scrolling or animating, lower when the screen is still. |
| Battery and heat | Pause iOS in the background, keep light work on the efficiency cores, and switch off iOS services the phone cannot use. |
| Battery health | Show Android's real battery data in iOS Settings → Battery. |
| Camera | Hand iOS more of the phone's lenses (ultra-wide, telephoto) where Android allows it. |
| Microphone and location | Connect the phone's microphone and location to iOS. |
| Face unlock | Use Android's own face or fingerprint check for unlock. This is a convenience feature and is not equal to Face ID's hardware security. |
| Home screen mode | Optionally make Twinboot the phone's Home app, so iOS opens when you press Home. |

First target device: Samsung Galaxy S23 Ultra (Snapdragon 8 Gen 2, Adreno 740).

## What Twinboot will not do

- Run App Store apps. Their encryption only opens on a real iPhone.
- Provide iCloud, Apple ID, iMessage or FaceTime. These need Apple's security chip.
- Ship any Apple software. As in iDroid, the firmware is downloaded from Apple's servers on
  your own device, and complying with Apple's license is up to you.

## Credits and license

Twinboot is a fork of [iDroid](https://github.com/tiann/iDroid) by tiann and its contributors,
and is licensed under the GNU GPL, version 3 or later ([LICENSE](LICENSE)). Twinboot is not
iDroid: it has its own name and icon, as iDroid's [TRADEMARKS.md](TRADEMARKS.md) requires.
Improvements that suit iDroid are offered back upstream as pull requests.

Twinboot is not affiliated with, endorsed by or sponsored by Apple Inc. iPhone, iOS and Face ID
are trademarks of Apple Inc. Android is a trademark of Google LLC. Galaxy is a trademark of
Samsung Electronics Co., Ltd.

## More from ECOMHUTSY

Twinboot is maintained by [ECOMHUTSY](https://ecomhutsy.com). Our other products:

- [ECOMHUTSY Team Monitoring](https://ecomhutsy.com): time tracking, attendance and activity
  monitoring for remote and office teams.
- [Claud Agency](https://agency.ecomhutsy.com): see your Claude Code agents and skills work in
  a live pixel-art office, plus a directory of Claude Code skills.
- [CombinePost](https://combinepost.com): a browser video studio with captions, resizing and
  per-platform checks for social media.
- ECOMHUTSY Webmail: read all your mailboxes in one app, for
  [Windows](https://webmaildesktop.com) and [Android](https://webmailapk.com).
