package com.example.copilotlab;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

  private static final int PORT = 8080;
  private final UserService userService = new UserService();

  public static void main(String[] args) throws IOException {
    new App().start();
  }

  public void start() throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", PORT), 0);
    server.createContext("/", this::handleIndex);
    server.start();
    System.out.printf("Java Copilot Lab running at http://localhost:%d%n", PORT);
  }

  private void handleIndex(HttpExchange exchange) throws IOException {
    Map<String, String> query = parseQuery(exchange.getRequestURI().getRawQuery());
    String searchText = query.getOrDefault("search", "");
    List<User> users = userService.findUsers(searchText);
    String response = renderPage(searchText, users);

    exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
    byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
    exchange.sendResponseHeaders(200, bytes.length);

    try (OutputStream output = exchange.getResponseBody()) {
      output.write(bytes);
    }
  }

  private String renderPage(String searchText, List<User> users) {
    String results = users.isEmpty()
        ? "<p>No users matched your search.</p>"
        : users.stream()
            .map(user -> "<li><strong>" + escape(user.name()) + "</strong><span>"
                + escape(user.role()) + "</span><small>" + escape(user.team()) + " team</small></li>")
            .collect(Collectors.joining());

    String resultSummary = users.isEmpty()
        ? ""
        : "<div class=\"results-summary\"><strong>" + users.size()
            + " result" + (users.size() == 1 ? "" : "s") + "</strong> found</div>";

    String notice = (searchText == null || searchText.isBlank())
        ? "Enter a name to filter the sample user list."
        : "Showing matches for <strong>" + escape(searchText) + "</strong>.";

    return """
        <html lang="en">
        <head>
          <meta charset="utf-8">
          <meta name="viewport" content="width=device-width, initial-scale=1">
          <title>Java Copilot Lab</title>
          <style>
            body { margin: 0; font-family: "Segoe UI", system-ui, sans-serif; background: #f5f7fa; color: #1f2328; }
            main { width: min(960px, calc(100%% - 32px)); margin: 48px auto; }
            .hero { padding: 32px; background: #24292f; color: #fff; border-radius: 18px; }
            .eyebrow { margin: 0 0 8px; color: #8ec5ff; font-weight: 700; text-transform: uppercase; letter-spacing: .08em; }
            .card { margin-top: 24px; padding: 28px; background: #fff; border: 1px solid #d0d7de; border-radius: 18px; }
            label { display: block; margin-bottom: 8px; font-weight: 700; }
            .form-row { display: flex; gap: 10px; }
            input { flex: 1; padding: 10px 12px; border: 1px solid #d0d7de; border-radius: 8px; font-size: 1rem; }
            button { padding: 10px 16px; border: 0; border-radius: 8px; background: #0078d4; color: #fff; font-weight: 700; }
            .notice { margin-top: 16px; padding: 12px; background: #eaf4ff; border: 1px solid #b6ddff; border-radius: 8px; }
            ul { padding: 0; list-style: none; }
            li { display: grid; gap: 4px; margin: 10px 0; padding: 14px; border: 1px solid #d0d7de; border-radius: 10px; }
            span, small { color: #57606a; }
            footer { margin-top: 24px; color: #94a3b8; font-size: .9rem; }
          </style>
        </head>
        <body>
          <main>
            <section class="hero">
              <p class="eyebrow">Modern Java Development</p>
              <h1>Java Copilot Lab</h1>
              <p>Hello from Java inside a devcontainer.</p>
            </section>
            <section class="card">
              return """
                      <html lang="en">
                      <head>
                        <meta charset="utf-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1">
                        <title>Java Copilot Lab</title>
                        <style>
                          :root { --bg:#0f1724; --card:#0b1220; --muted:#94a3b8; --accent:#60a5fa; --glass: rgba(255,255,255,0.03); }
                          * { box-sizing: border-box; }
                          body { margin: 0; font-family: Inter, system-ui, -apple-system, "Segoe UI", Roboto, "Helvetica Neue", Arial; background: linear-gradient(180deg,#071029 0%, #071a2b 100%); color: #e6eef8; }
                          header { padding: 28px 20px; display:flex; align-items:center; gap:20px; max-width:1100px; margin: 20px auto 0; }
                          .brand { font-weight:800; font-size:1.25rem; color:var(--accent); }
                          main { max-width:1100px; margin: 18px auto; padding: 0 20px 40px; }
                          .panel { background: linear-gradient(180deg, rgba(255,255,255,0.02), rgba(255,255,255,0.01)); border-radius:14px; padding:20px; border:1px solid rgba(255,255,255,0.03); }
                          .search-row { display:flex; gap:12px; align-items:center; }
                          input[type="text"] { flex:1; padding:12px 14px; border-radius:10px; border:1px solid rgba(255,255,255,0.06); background:rgba(255,255,255,0.02); color:inherit; }
                          button { background:var(--accent); color:#07203a; border:0; padding:10px 14px; border-radius:10px; font-weight:700; cursor:pointer; }
                          .meta { margin-top:12px; color:var(--muted); font-size:.95rem; }
                          .grid { display:grid; grid-template-columns: repeat(auto-fill, minmax(260px, 1fr)); gap:16px; margin-top:18px; }
                          .card { background: linear-gradient(180deg, rgba(255,255,255,0.02), rgba(0,0,0,0.02)); padding:14px; border-radius:12px; border:1px solid rgba(255,255,255,0.03); }
                          .card h4 { margin:0 0 6px 0; font-size:1.05rem; }
                          .meta-row { display:flex; gap:10px; align-items:center; color:var(--muted); font-size:0.9rem; }
                          .badge { padding:4px 8px; border-radius:999px; background:var(--glass); color:var(--muted); font-weight:600; font-size:0.85rem; }
                          .empty { padding:28px; text-align:center; color:var(--muted); }
                          footer { max-width:1100px; margin: 28px auto 40px; color:var(--muted); font-size:.9rem; text-align:center; }
                        </style>
                      </head>
                      <body>
                        <header>
                          <div class="brand">Java Copilot Lab</div>
                          <div style="flex:1"></div>
                        </header>
                        <main>
                          <div class="panel">
                            <div style="display:flex;justify-content:space-between;align-items:center;gap:20px;flex-wrap:wrap;">
                              <div>
                                <h2 style="margin:0">User search</h2>
                                <div class="meta">Search the sample users by name, role, or team.</div>
                              </div>
                              <form method="get" action="/" style="min-width:260px;">
                                <div class="search-row">
                                  <input id="search" name="search" type="text" value="%s" placeholder="Try Ada, Grace, or Linus">
                                  <button type="submit">Search</button>
                                </div>
                              </form>
                            </div>
                            <div class="meta">%s</div>
                            %s
                            <div class="grid">
                              %s
                            </div>
                            %s
                          </div>
                        </main>
                        <footer>Built with plain Java HTTP server • Responsive card layout</footer>
                      </body>
                      </html>
                      """.formatted(
                  escape(searchText),
                  notice,
                  resultSummary.isBlank() ? "" : resultSummary,
                  users.isEmpty() ? "<div class=\"empty\">No results.</div>" : results,
                  ""
              );
  }
}
