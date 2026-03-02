package com;

import dev.tamboui.toolkit.element.Element;
import dev.tamboui.toolkit.elements.Panel;

import static dev.tamboui.toolkit.Toolkit.*;

class TodoView {
  private final TodoController controller;

  public TodoView(TodoController controller) {
    this.controller = controller;
  }

  Panel render() {
    return panel("Todo List",
            renderList(),
            spacer(),
            renderInput(),
            renderHelp()
    ).rounded().id("main").focusable();
  }


  private Element renderHelp() {
    var help = controller.isEditing()
            ? "[Enter] Save [Esc] Cancel"
            : "[a] Add [Space] Toggle [d] Delete [↑/↓] Move [q] Quit";
    return text(help).dim();
  }

  private Element renderList() {
    var items = controller.getItems();

    if (items.isEmpty()) {
      return text("No items. Press 'a' to add one.").dim().italic();
    }

    var elements = new Element[items.size()];
    for (int i = 0; i < items.size(); i++) {
      elements[i] = renderItem(i, items.get(i));
    }

    return column(elements);
  }

  private Element renderItem(int index, TodoItem item) {
    var checkbox = item.done() ? "[x]" : "[ ]";
    var element = text(checkbox + " " + item.text());

    if (index == controller.getHighlightedRow()) {
      element = element.reversed();
    }

    if (item.done()) {
      element = element.dim().crossedOut();
    }

    return element;
  }

  private Element renderInput() {
    if (!controller.isEditing()) {
      return text("");
    }

    return row(
            text("New: ").cyan(),
            textInput(controller.getInputState()).fill()
    );
  }

}
