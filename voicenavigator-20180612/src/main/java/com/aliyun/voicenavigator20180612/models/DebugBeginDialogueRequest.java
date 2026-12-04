// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class DebugBeginDialogueRequest extends TeaModel {
    /**
     * <p>The called number.</p>
     * 
     * <strong>example:</strong>
     * <p>10086</p>
     */
    @NameInMap("CalledNumber")
    public String calledNumber;

    /**
     * <p>The calling number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>135815*****</p>
     */
    @NameInMap("CallingNumber")
    public String callingNumber;

    /**
     * <p>The session ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8a503680-815d-473e-a9b0-e010f47a64d2</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <p>The session information.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("InitialContext")
    public String initialContext;

    /**
     * <p>The scenario ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8a9bdaa895a748528a15b50c281e6474</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether to use sandbox mode.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ShouldUseSandBox")
    public Boolean shouldUseSandBox;

    public static DebugBeginDialogueRequest build(java.util.Map<String, ?> map) throws Exception {
        DebugBeginDialogueRequest self = new DebugBeginDialogueRequest();
        return TeaModel.build(map, self);
    }

    public DebugBeginDialogueRequest setCalledNumber(String calledNumber) {
        this.calledNumber = calledNumber;
        return this;
    }
    public String getCalledNumber() {
        return this.calledNumber;
    }

    public DebugBeginDialogueRequest setCallingNumber(String callingNumber) {
        this.callingNumber = callingNumber;
        return this;
    }
    public String getCallingNumber() {
        return this.callingNumber;
    }

    public DebugBeginDialogueRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public DebugBeginDialogueRequest setInitialContext(String initialContext) {
        this.initialContext = initialContext;
        return this;
    }
    public String getInitialContext() {
        return this.initialContext;
    }

    public DebugBeginDialogueRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DebugBeginDialogueRequest setShouldUseSandBox(Boolean shouldUseSandBox) {
        this.shouldUseSandBox = shouldUseSandBox;
        return this;
    }
    public Boolean getShouldUseSandBox() {
        return this.shouldUseSandBox;
    }

}
