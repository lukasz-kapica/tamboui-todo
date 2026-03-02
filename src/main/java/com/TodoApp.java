package com;

import dev.tamboui.toolkit.app.ToolkitRunner;

public class TodoApp {

  static void main() throws Exception {
    var controller = new TodoController();
    var view = new TodoView(controller);
    var keyHandler = new TodoKeyHandler(controller);

    controller.addItem(new TodoItem("Learn TamboUI", false));
    controller.addItem(new TodoItem("Build awesome apps", false));

    try (var runner = ToolkitRunner.create()) {
      runner.run(() -> view.render().onKeyEvent(keyHandler::handleKey));
    }
  }

}
