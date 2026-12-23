// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAnalysisOutput extends TeaModel {
    /**
     * <p>单次运行允许输出的最大行数，须为正整数，范围 1 至 2147483646。</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("maxRows")
    public Long maxRows;

    /**
     * <p>逻辑输出表名，匹配 [a-z][a-z0-9_]{0,127}；运行时附加 runId 后缀直接写入空间创建者配置的目标 Paimon 库。</p>
     * 
     * <strong>example:</strong>
     * <p>overlap_summary</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>该分析版本提交时冻结的目标输出库信息（来自空间创建者的 outputDestination 配置），提交分析请求时无需填写。</p>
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
