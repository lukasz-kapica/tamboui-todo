package com;

import dev.tamboui.toolkit.event.EventResult;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.event.KeyEvent;

import static dev.tamboui.toolkit.Toolkit.handleTextInputKey;

class TodoKeyHandler {

  private final TodoController controller;

  public TodoKeyHandler(TodoController controller) {
    this.controller = controller;
  }

  public EventResult handleKey(KeyEvent event) {
    if (controller.isEditing()) {
      return handleInEditingMode(event);
    }
    return handleInPreviewMode(event);
  }

  private EventResult handleInEditingMode(KeyEvent event) {
    if (event.isCancel()) {
      controller.cancelEditing();
      return EventResult.HANDLED;
    }

    if (event.isKey(KeyCode.ENTER)) {
      controller.submit();
      return EventResult.HANDLED;
    }

    if (handleTextInputKey(controller.getInputState(), event)) {
      return EventResult.HANDLED;
    }

    return EventResult.UNHANDLED;
  }

  private EventResult handleInPreviewMode(KeyEvent event) {
    if (event.isChar('a')) {
      controller.startEditing();
      return EventResult.HANDLED;
    }

    if (event.isUp()) {
      controller.cursorUp();
      return EventResult.HANDLED;
    }

    if (event.isDown()) {
      controller.cursorDown();
      return EventResult.HANDLED;
    }

    if (event.isSelect()) {
      controller.toggle();
      return EventResult.HANDLED;
    }

    if (event.isChar('d')) {
      controller.delete();
      return EventResult.HANDLED;
    }

    return EventResult.UNHANDLED;
  }
}
