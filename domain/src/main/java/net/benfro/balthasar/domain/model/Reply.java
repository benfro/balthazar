package net.benfro.balthasar.domain.model;

/**
 * A single answer within a {@link ReplySet}: either free text, or a reference to one of the
 * answered question's options. "Multi" categories are represented by several {@code Reply}s
 * under one {@link ReplySet}, not by a field here.
 */
public sealed interface Reply permits TextReply, OptionReply {
}
