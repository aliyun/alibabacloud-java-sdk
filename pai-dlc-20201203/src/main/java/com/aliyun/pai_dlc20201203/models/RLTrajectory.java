// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLTrajectory extends TeaModel {
    /**
     * <p>The timestamp of the latest event in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1787293215480</p>
     */
    @NameInMap("LatestTimestampMs")
    public Long latestTimestampMs;

    /**
     * <p>The trajectory index.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("SampleIndex")
    public String sampleIndex;

    /**
     * <p>A value of trained indicates that training is complete, eval indicates an evaluation trajectory, discarded indicates a discarded trajectory, and cancelled indicates a canceled trajectory. An empty string indicates that the terminal state is not yet recorded.</p>
     * 
     * <strong>example:</strong>
     * <p>trained</p>
     */
    @NameInMap("TerminalState")
    public String terminalState;

    /**
     * <p>The number of trace lines.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TraceCount")
    public Long traceCount;

    public static RLTrajectory build(java.util.Map<String, ?> map) throws Exception {
        RLTrajectory self = new RLTrajectory();
        return TeaModel.build(map, self);
    }

    public RLTrajectory setLatestTimestampMs(Long latestTimestampMs) {
        this.latestTimestampMs = latestTimestampMs;
        return this;
    }
    public Long getLatestTimestampMs() {
        return this.latestTimestampMs;
    }

    public RLTrajectory setSampleIndex(String sampleIndex) {
        this.sampleIndex = sampleIndex;
        return this;
    }
    public String getSampleIndex() {
        return this.sampleIndex;
    }

    public RLTrajectory setTerminalState(String terminalState) {
        this.terminalState = terminalState;
        return this;
    }
    public String getTerminalState() {
        return this.terminalState;
    }

    public RLTrajectory setTraceCount(Long traceCount) {
        this.traceCount = traceCount;
        return this;
    }
    public Long getTraceCount() {
        return this.traceCount;
    }

}
