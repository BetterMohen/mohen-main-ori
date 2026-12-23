package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

/* JADX INFO: loaded from: classes3.dex */
public final class MappingEndEvent extends CollectionEndEvent {
    public MappingEndEvent(Mark mark, Mark mark2) {
        super(mark, mark2);
    }

    @Override // org.yaml.snakeyaml.events.Event
    /* JADX INFO: renamed from: is */
    public boolean mo394is(Event.EnumC2607ID enumC2607ID) {
        return Event.EnumC2607ID.MappingEnd == enumC2607ID;
    }
}
