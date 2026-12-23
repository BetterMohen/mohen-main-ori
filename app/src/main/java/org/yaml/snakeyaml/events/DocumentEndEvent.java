package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

/* JADX INFO: loaded from: classes3.dex */
public final class DocumentEndEvent extends Event {
    private final boolean explicit;

    public DocumentEndEvent(Mark mark, Mark mark2, boolean z) {
        super(mark, mark2);
        this.explicit = z;
    }

    public boolean getExplicit() {
        return this.explicit;
    }

    @Override // org.yaml.snakeyaml.events.Event
    /* JADX INFO: renamed from: is */
    public boolean mo394is(Event.EnumC2607ID enumC2607ID) {
        return Event.EnumC2607ID.DocumentEnd == enumC2607ID;
    }
}
