// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAnalysisOutput extends TeaModel {
    /**
     * <p>The maximum number of rows allowed for output in a single run. The value must be a positive integer ranging from 1 to 2147483646.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("maxRows")
    public Long maxRows;

    /**
     * <p>The name of the logical output table, which must match the regular expression [a-z][a-z0-9_]{0,127}. At runtime, a runId suffix is appended, and the data is written directly to the destination Paimon database configured by the workspace creator.</p>
     * 
     * <strong>example:</strong>
     * <p>overlap_summary</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The destination output database information frozen when the analysis version is submitted. This information is derived from the outputDestination configuration of the workspace creator and does not need to be specified when submitting an analysis request.</p>
     */
    @NameInMap("outputDestination")
    public CleanRoomOutputDestination outputDestination;

    public static CleanRoomAnalysisOutput build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAnalysisOutput self = new CleanRoomAnalysisOutput();
        return TeaModel.build(map, self);
    }

    public CleanRoomAnalysisOutput setMaxRows(Long maxRows) {
        this.maxRows = maxRows;
        return this;
    }
    public Long getMaxRows() {
        return this.maxRows;
    }

    public CleanRoomAnalysisOutput setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CleanRoomAnalysisOutput setOutputDestination(CleanRoomOutputDestination outputDestination) {
        this.outputDestination = outputDestination;
        return this;
    }
    public CleanRoomOutputDestination getOutputDestination() {
        return this.outputDestination;
    }

}
