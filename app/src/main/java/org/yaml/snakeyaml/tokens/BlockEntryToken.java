package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;

/* JADX INFO: loaded from: classes3.dex */
public final class BlockEntryToken extends Token {
    public BlockEntryToken(Mark mark, Mark mark2) {
        super(mark, mark2);
    }

    @Override // org.yaml.snakeyaml.tokens.Token
    public Token.EnumC2615ID getTokenId() {
        return Token.EnumC2615ID.BlockEntry;
    }
}
