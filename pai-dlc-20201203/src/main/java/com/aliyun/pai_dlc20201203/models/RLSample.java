// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLSample extends TeaModel {
    /**
     * <p>The global step to which the latest matched evaluation reward event belongs when GlobalStep or Task is specified. The value is returned as a decimal string. This field is omitted if the global step is not recorded for the event.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("GlobalStep")
    public String globalStep;

    /**
     * <p>The detail of the latest event.</p>
     * 
     * <strong>example:</strong>
     * <p>actor_parameters_updated</p>
     */
    @NameInMap("LatestDetail")
    public String latestDetail;

    /**
     * <p>The stage of the latest event.</p>
     * 
     * <strong>example:</strong>
     * <p>TRAIN_UPDATE</p>
     */
    @NameInMap("LatestStage")
    public String latestStage;

    /**
     * <p>The latest sample status.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPLETE</p>
     */
    @NameInMap("LatestStatus")
    public String latestStatus;

    /**
     * <p>The timestamp of the latest event in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1787293215480</p>
     */
    @NameInMap("LatestTimestampMs")
    public Long latestTimestampMs;

    /**
     * <p>The sample UID.</p>
     * 
     * <strong>example:</strong>
     * <p>321fa56f-e1e5-4eb3-8047-db7a230c9a75</p>
     */
    @NameInMap("PromptUid")
    public String promptUid;

    /**
     * <p>The trajectory index represented as a numeric string.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("SampleIndex")
    public String sampleIndex;

    /**
     * <p>Valid values:</p>
     * <ul>
     * <li>trained: Training is completed.</li>
     * <li>eval: Evaluation trajectory.</li>
     * <li>discarded: Discarded.</li>
     * <li>cancelled: Cancelled.
     * An empty string indicates that the terminal state is not yet recorded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>trained</p>
     */
    @NameInMap("TerminalState")
    public String terminalState;

    /**
     * <p>The number of event records for the trajectory within the query window. When GlobalStep or Task is specified, only matched evaluation reward events are counted.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TraceCount")
    public Long traceCount;

    public static RLSample build(java.util.Map<String, ?> map) throws Exception {
        RLSample self = new RLSample();
        return TeaModel.build(map, self);
    }

    public RLSample setGlobalStep(String globalStep) {
        this.globalStep = globalStep;
        return this;
    }
    public String getGlobalStep() {
        return this.globalStep;
    }

    public RLSample setLatestDetail(String latestDetail) {
        this.latestDetail = latestDetail;
        return this;
    }
    public String getLatestDetail() {
        return this.latestDetail;
    }

    public RLSample setLatestStage(String latestStage) {
        this.latestStage = latestStage;
        return this;
    }
    public String getLatestStage() {
        return this.latestStage;
    }

    public RLSample setLatestStatus(String latestStatus) {
        this.latestStatus = latestStatus;
        return this;
    }
    public String getLatestStatus() {
        return this.latestStatus;
    }

    public RLSample setLatestTimestampMs(Long latestTimestampMs) {
        this.latestTimestampMs = latestTimestampMs;
        return this;
    }
    public Long getLatestTimestampMs() {
        return this.latestTimestampMs;
    }

    public RLSample setPromptUid(String promptUid) {
        this.promptUid = promptUid;
        return this;
    }
    public String getPromptUid() {
        return this.promptUid;
    }

    public RLSample setSampleIndex(String sampleIndex) {
        this.sampleIndex = sampleIndex;
        return this;
    }
    public String getSampleIndex() {
        return this.sampleIndex;
    }

    public RLSample setTerminalState(String terminalState) {
        this.terminalState = terminalState;
        return this;
    }
    public String getTerminalState() {
        return this.terminalState;
    }

    public RLSample setTraceCount(Long traceCount) {
        this.traceCount = traceCount;
        return this;
    }
    public Long getTraceCount() {
        return this.traceCount;
    }

}
