package com.mohen.edu.main.action;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ActionCollection {
    private static ActionCollection me;
    private List<ActionEntity> actions = new ArrayList();
    private List<ActionEntity> cacheActions = new ArrayList();
    private String curCourseId = "";
    private String curKnowledgeId = "";

    public static ActionCollection getInstance() {
        if (me == null) {
            me = new ActionCollection();
        }
        return me;
    }

    public void setActions(List<ActionEntity> list) {
        this.actions = list;
    }

    public List<ActionEntity> getCacheActions() {
        return this.cacheActions;
    }

    public void setCacheActions(List<ActionEntity> list) {
        this.cacheActions = list;
    }

    public String getCurCourseId() {
        return this.curCourseId;
    }

    public void setCurCourseId(String str) {
        this.curCourseId = str;
    }

    public String getCurKnowledgeId() {
        return this.curKnowledgeId;
    }

    public void setCurKnowledgeId(String str) {
        this.curKnowledgeId = str;
    }

    public synchronized void addAction(ActionEntity actionEntity) {
        if (!actionEntity.getKid().equals("") && !actionEntity.getSid().equals("")) {
            this.actions.add(actionEntity);
        }
    }

    public synchronized List<ActionEntity> getCurrentActions() {
        this.cacheActions.clear();
        for (int i = 0; i < this.actions.size(); i++) {
            this.cacheActions.add(this.actions.get(i));
            this.actions.remove(i);
        }
        return this.cacheActions;
    }

    public synchronized void submitActionSuccess() {
        this.cacheActions.clear();
    }

    public synchronized void submitActionFail() {
        for (int i = 0; i < this.cacheActions.size(); i++) {
            this.actions.add(this.cacheActions.get(i));
        }
        this.cacheActions.clear();
    }
}
