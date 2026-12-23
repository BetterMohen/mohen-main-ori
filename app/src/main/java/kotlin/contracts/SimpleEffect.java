package kotlin.contracts;

import com.mohen.edu.main.action.SysInfo;
import kotlin.IgnorableReturnValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: Effect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§\u0084\bb\u0002\b\u0006b\u0002\b\u0007b\u0002\b\bÊ\u0001\u0002\b\u0006Ê\u0001\u0002\b\u0007Ê\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¨\u0006\t"}, m96d2 = {"Lkotlin/contracts/SimpleEffect;", "Lkotlin/contracts/Effect;", "implies", "Lkotlin/contracts/ConditionalEffect;", "booleanExpression", "", "Lkotlin/internal/ContractsDsl;", "Lkotlin/contracts/ExperimentalContracts;", "Lkotlin/IgnorableReturnValue;", "kotlin-stdlib", "Lkotlin/SinceKotlin;", SysInfo._NAME_LAUNCHER_VERSION, "1.3"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public interface SimpleEffect extends Effect {
    @IgnorableReturnValue
    ConditionalEffect implies(boolean booleanExpression);
}
