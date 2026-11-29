# JavaFX Web Browser

A simple desktop web browser written in Java with JavaFX's `WebView`.

**Tech:** Java, JavaFX (WebView, WebEngine, FXML)

<!-- Pick ONE line below and delete the other before committing:
Personal project to practise JavaFX and event-driven GUI programming.
Built by following a JavaFX tutorial to learn the WebView API.
-->

## Features

- Type an address and load the page (`https://` is added for you)
- Refresh, back and forward using the page history
- Zoom in and zoom out
- Print the browsing history to the console
- A button that runs JavaScript in the page (it redirects to YouTube as a demo)

## How it's built

- `Main.java` loads the FXML layout and starts the window.
- `Controller.java` handles the buttons. It uses `WebEngine` to load pages and run JavaScript, and `WebHistory` for back, forward and history.
- `WebPage.fxml` defines the layout.

## Running it

Open the project in Eclipse or IntelliJ with the JavaFX SDK added to the module path, then run `Main.java`.

## What I'd improve

- Back and forward crash when there's no previous or next page. They should check the history index first.
- Typing a full URL (`https://...`) breaks loading, because `https://` is always added in front.
- Add bookmarks and a visible history panel.
