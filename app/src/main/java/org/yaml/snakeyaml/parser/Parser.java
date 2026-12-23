package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.events.Event;

/* JADX INFO: loaded from: classes3.dex */
public interface Parser {
    boolean checkEvent(Event.EnumC2607ID enumC2607ID);

    Event getEvent();

    Event peekEvent();
}
