// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetRLFlowAnalysisRequest extends TeaModel {
    /**
     * <p>The end time of the query window in UTC RFC3339 format. Default value: the current time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-07T00:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The start time of the query window in UTC RFC3339 format. Default value: EndTime minus 7 days.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-04T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The trajectory type. The value is case-sensitive. Set to train to select training sampling trajectories, or eval to select evaluation trajectories. If this parameter is omitted or left empty, the evaluation process is analyzed when only evaluation trajectories exist in the window. Otherwise, the training process is analyzed.</p>
     * 
     * <strong>example:</strong>
     * <p>eval</p>
     */
    @NameInMap("TrajectoryKind")
    public String trajectoryKind;

    public static GetRLFlowAnalysisRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRLFlowAnalysisRequest self = new GetRLFlowAnalysisRequest();
        return TeaModel.build(map, self);
    }

    public GetRLFlowAnalysisRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetRLFlowAnalysisRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetRLFlowAnalysisRequest setTrajectoryKind(String trajectoryKind) {
        this.trajectoryKind = trajectoryKind;
        return this;
    }
    public String getTrajectoryKind() {
        return this.trajectoryKind;
    }

}
