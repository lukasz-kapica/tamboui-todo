package com;

import dev.tamboui.widgets.input.TextInputState;

import java.util.ArrayList;
import java.util.List;

public class TodoController {
  private final List<TodoItem> items = new ArrayList<>();
  private final TextInputState inputState = new TextInputState();
  private int highlightedRow = 0;
  private boolean editing = false;

  public List<TodoItem> getItems() {
    return List.copyOf(items);
  }

  public int getHighlightedRow() {
    return highlightedRow;
  }

  public TextInputState getInputState() {
    return inputState;
  }

  public boolean isEditing() {
    return editing;
  }

  public boolean isEmpty() {
    return items.isEmpty();
  }

  public void cursorUp() {
    highlightedRow = Math.max(highlightedRow -1, 0);
  }

  public void cursorDown() {
    highlightedRow = Math.min(highlightedRow + 1, items.size() - 1);
  }

  public void toggle() {
    if (items.isEmpty()) {
      return;
    }
    var item = items.get(highlightedRow);
    items.set(highlightedRow, new TodoItem(item.text(), !item.done()));
  }

  public void delete() {
    if (items.isEmpty()) {
      return;
    }

    items.remove(highlightedRow);

    if (highlightedRow >= items.size()) {
      cursorUp();
    }
  }

  public void startEditing() {
    editing = true;
  }

  public void cancelEditing() {
    editing = false;
    inputState.clear();
  }

//  public void typeChar(char c) {
//    textInput.append(c);
//  }
//
//  public void backspace() {
//    if (textInput.isEmpty()) {
//      return;
//    }
//
//    textInput.setLength(textInput.length() - 1);
//  }

  public void submit() {
    if (inputState.length() > 0) {
      items.add(new TodoItem(inputState.text(), false));
      highlightedRow = items.size() - 1;
    }
    cancelEditing();
  }

  public void addItem(TodoItem item) {
    items.add(item);
  }

}
