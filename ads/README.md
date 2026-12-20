# Main Menu Advertisements — Quick Guide

Edit [`ads.json`](ads.json) right on GitHub to control the **16:9 Main Menu banner** inside Jupiter Client. No client rebuild or update is required!

## Default Behavior (When `ads` is Empty)
When `"ads": []` (or `"enabled": false`), Jupiter Client automatically shows a glassmorphic **"ADVERTISE HERE"** card with **`carbono2@yahoo.com`**. Clicking it copies the email to the player's clipboard and prompts to open their mail app.

## How to Add an Ad (30 Seconds)
1. Upload a **16:9 banner image** (recommended `640×360` or `1280×720`, PNG or JPG, under `6 MB`) into [`ads/images/`](images/).
2. Open [`ads.json`](ads.json) and add an entry inside `"ads": [ ... ]`:

```json
{
  "enabled": true,
  "slide_seconds": 6,
  "transition_seconds": 0.5,
  "contact_email": "carbono2@yahoo.com",
  "ads": [
    {
      "id": "my-server",
      "image": "images/my-server.png",
      "url": "https://example.com",
      "title": "My SMP Server",
      "enabled": true
    },
    {
      "id": "second-sponsor",
      "image": "images/sponsor2.jpg",
      "url": "https://discord.gg/example",
      "title": "Join Our Discord",
      "enabled": true
    }
  ]
}
```

## Options
| Field | Description |
| :--- | :--- |
| `enabled` | Set `false` to pause all ads and show the `carbono2@yahoo.com` sponsor banner. |
| `slide_seconds` | How long each ad stays on screen (`2`–`60`, default `6`). Auto-pauses on hover. |
| `transition_seconds` | Smooth crossfade transition duration in seconds (default **`0.5`**). |
| `contact_email` | Email shown on the fallback sponsor banner (`carbono2@yahoo.com`). |
| `ads[].image` | Path inside `ads/` (e.g. `"images/banner.png"`) **or** a direct `https://` image URL. |
| `ads[].url` | Destination `http://` or `https://` link opened (with Minecraft's confirmation prompt) on click. |
| `ads[].title` | Optional short caption shown on hover (defaults to the link's domain name). |
| `ads[].enabled` | Optional — set `false` to temporarily hide one ad without deleting it. |

## Tips
- Any aspect ratio works (automatically center-cropped to `16:9` with anti-aliased rounded corners).
- Replacing an image file in `ads/images/` with the same filename updates automatically via HTTP ETag!
- In-game, players see updates on next launch (or immediately via **Settings → Updates → Refresh Ads**).
- To return to the **"ADVERTISE HERE"** banner, simply set `"ads": []` and commit.
