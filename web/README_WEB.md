# 🌐 Spin & Dare - Web Version

A web-based version of the Truth or Dare game that runs directly in your browser!

## 🚀 Quick Start

### Option 1: Open Directly
1. Simply open `index.html` in any modern web browser
2. That's it! No installation needed.

### Option 2: Local Server (Recommended)
For best experience, run a local server:

**Using Python:**
```bash
cd web
python -m http.server 8000
```
Then open: http://localhost:8000

**Using Node.js:**
```bash
cd web
npx http-server -p 8000
```
Then open: http://localhost:8000

**Using PHP:**
```bash
cd web
php -S localhost:8000
```
Then open: http://localhost:8000

## 📁 Files

- `index.html` - Main HTML file with UI
- `app.js` - JavaScript game logic
- All data is stored in browser localStorage (no server needed!)

## ✨ Features

- ✅ Works offline (no internet required after first load)
- ✅ All 100+ questions included
- ✅ Player management
- ✅ Random player selection
- ✅ Category filtering
- ✅ Statistics tracking
- ✅ Share functionality
- ✅ Responsive design (works on mobile too!)

## 🎮 How to Use

1. **First Launch**: Click "Get Started"
2. **Add Players**: Click the 👥 icon, add at least 2 players
3. **Play**: 
   - Click "🎯 Select Player"
   - Choose "Truth" or "Dare"
   - Optionally select a category
   - Complete the challenge!

## 💾 Data Storage

All data is stored locally in your browser using localStorage:
- Players list
- Games played count
- Streak counter
- Last played date

**Note**: Clearing browser data will reset all progress.

## 🌍 Deploy to Web

You can deploy this to any static hosting service:

- **GitHub Pages**: Push to a repo and enable Pages
- **Netlify**: Drag and drop the `web` folder
- **Vercel**: Deploy the `web` folder
- **Firebase Hosting**: Use Firebase CLI
- **Any web server**: Just upload the files!

## 🔧 Customization

Edit `app.js` to:
- Add more questions
- Change colors/styles
- Modify game logic
- Add new features

Edit `index.html` to:
- Change UI layout
- Update styling
- Add new sections

## 📱 Mobile Support

The web version is fully responsive and works great on:
- Desktop browsers
- Mobile phones
- Tablets
- Any device with a modern browser

## 🆚 Web vs Android

| Feature | Web Version | Android Version |
|---------|------------|-----------------|
| Installation | None needed | Install APK |
| Offline | ✅ Yes | ✅ Yes |
| Updates | Refresh page | App update |
| Storage | localStorage | Room Database |
| Platform | Any browser | Android only |

## 🐛 Troubleshooting

**Questions not showing?**
- Check browser console for errors
- Ensure `app.js` is loaded correctly

**Players not saving?**
- Check if localStorage is enabled
- Try clearing browser cache

**Styling issues?**
- Ensure all CSS is loaded
- Check browser compatibility

## 📄 License

Same as the main project - open source and free to use!

---

**Enjoy playing Truth or Dare in your browser! 🎲🔥**

