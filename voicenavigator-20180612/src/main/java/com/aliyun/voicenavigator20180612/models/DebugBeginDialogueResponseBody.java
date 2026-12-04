// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class DebugBeginDialogueResponseBody extends TeaModel {
    /**
     * <p>The action instruction.</p>
     * 
     * <strong>example:</strong>
     * <p>Broadcast</p>
     */
    @NameInMap("Action")
    public String action;

    /**
     * <p>The parameters of the action instruction.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;predictStopLongPauseConfig&quot;:&quot;{&quot;NoSemantics&quot;:1800, &quot;PauseIntent&quot;:2500, &quot;IncompleteSemantics&quot;:2000}&quot;,&quot;predictStopNluResponseMinTime&quot;:400,&quot;streamEnd&quot;:true,&quot;predictStopNluResponseMiddleWaitTime&quot;:5000,&quot;asrMaxEndSilence&quot;:600,&quot;predictStopAsrDelay&quot;:250,&quot;asrMaxBeginSilence&quot;:5000,&quot;predictStopVad&quot;:300,&quot;predictStopLongPause&quot;:1400,&quot;enableStreamChat&quot;:true}</p>
     */
    @NameInMap("ActionParams")
    public String actionParams;

    /**
     * <p>Indicates whether the IVR announcement can be interrupted.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Interruptible")
    public Boolean interruptible;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>14C39896-AE6D-4643-9C9A-E0566B2C2DDD</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The announcement content.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello, welcome to the intelligent assistant</p>
     */
    @NameInMap("TextResponse")
    public String textResponse;

    public static DebugBeginDialogueResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DebugBeginDialogueResponseBody self = new DebugBeginDialogueResponseBody();
        return TeaModel.build(map, self);
    }

    public DebugBeginDialogueResponseBody setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public DebugBeginDialogueResponseBody setActionParams(String actionParams) {
        this.actionParams = actionParams;
        return this;
    }
    public String getActionParams() {
        return this.actionParams;
    }

    public DebugBeginDialogueResponseBody setInterruptible(Boolean interruptible) {
        this.interruptible = interruptible;
        return this;
    }
    public Boolean getInterruptible() {
        return this.interruptible;
    }

    public DebugBeginDialogueResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DebugBeginDialogueResponseBody setTextResponse(String textResponse) {
        this.textResponse = textResponse;
        return this;
    }
    public String getTextResponse() {
        return this.textResponse;
    }

}
