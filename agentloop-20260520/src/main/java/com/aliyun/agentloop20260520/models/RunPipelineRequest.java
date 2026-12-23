// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class RunPipelineRequest extends TeaModel {
    /**
     * <p>The backfill configuration. If provided, you must specify a start time and an end time, with a maximum span of 30 days. If omitted, the standard run semantics apply.</p>
     */
    @NameInMap("backfill")
    public RunPipelineRequestBackfill backfill;

    /**
     * <p>The start time of the data processing window in UNIX seconds. This parameter is required for SQL pipelines and time window-based WorkItem sources. It can be omitted for checkpoint-based WorkItem sources such as Dataset and Logstore Pull.</p>
     * 
     * <strong>example:</strong>
     * <p>1735660800</p>
     */
    @NameInMap("fromTime")
    public Long fromTime;

    /**
     * <p>The output control settings. SQL pipelines support overriding these settings. WorkItem pipelines use the saved sink configurations and must keep the default values.</p>
     */
    @NameInMap("output")
    public RunPipelineRequestOutput output;

    /**
     * <p>The end time of the data processing window in UNIX seconds. This parameter must be provided together with fromTime and must be greater than fromTime when a time window is applicable. It can be omitted for checkpoint-based WorkItem sources.</p>
     * 
     * <strong>example:</strong>
     * <p>1735747200</p>
     */
    @NameInMap("toTime")
    public Long toTime;

    public static RunPipelineRequest build(java.util.Map<String, ?> map) throws Exception {
        RunPipelineRequest self = new RunPipelineRequest();
        return TeaModel.build(map, self);
    }

    public RunPipelineRequest setBackfill(RunPipelineRequestBackfill backfill) {
        this.backfill = backfill;
        return this;
    }
    public RunPipelineRequestBackfill getBackfill() {
        return this.backfill;
    }

    public RunPipelineRequest setFromTime(Long fromTime) {
        this.fromTime = fromTime;
        return this;
    }
    public Long getFromTime() {
        return this.fromTime;
    }

    public RunPipelineRequest setOutput(RunPipelineRequestOutput output) {
        this.output = output;
        return this;
    }
    public RunPipelineRequestOutput getOutput() {
        return this.output;
    }

    public RunPipelineRequest setToTime(Long toTime) {
        this.toTime = toTime;
        return this;
    }
    public Long getToTime() {
        return this.toTime;
    }

    public static class RunPipelineRequestBackfill extends TeaModel {
        /**
         * <p>The UUID v4 for this confirmation, shared across all windows.</p>
         * 
         * <strong>example:</strong>
         * <p>e806cf4b-3548-45cc-9404-0f1567aa2147</p>
         */
        @NameInMap("backfillId")
        public String backfillId;

        /**
         * <p>The UUID v4 for single-window submission, which remains unchanged during network retries.</p>
         * 
         * <strong>example:</strong>
         * <p>239ec39b-ed3a-42ba-b41a-56034edc82d6</p>
         */
        @NameInMap("clientToken")
        public String clientToken;

        /**
         * <p>The saved pipeline version confirmed by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("expectedVersion")
        public Integer expectedVersion;

        /**
         * <p>The business key columns used to match the original table. You must select at least one column. Records are considered identical only if the values of all selected columns are the same.</p>
         */
        @NameInMap("keyColumns")
        public java.util.List<String> keyColumns;

        /**
         * <p>The conflict resolution policy for business keys. Valid values:</p>
         * <ul>
         * <li>SkipExisting: Skips existing records.</li>
         * <li>UpdateExisting: Updates only the changed writable columns when the business key uniquely matches.
         * Both policies insert missing records. Default value: SkipExisting. When overwriting, you must retain at least one updatable non-business key field.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SkipExisting</p>
         */
        @NameInMap("onConflict")
        public String onConflict;

        public static RunPipelineRequestBackfill build(java.util.Map<String, ?> map) throws Exception {
            RunPipelineRequestBackfill self = new RunPipelineRequestBackfill();
            return TeaModel.build(map, self);
        }

        public RunPipelineRequestBackfill setBackfillId(String backfillId) {
            this.backfillId = backfillId;
            return this;
        }
        public String getBackfillId() {
            return this.backfillId;
        }

        public RunPipelineRequestBackfill setClientToken(String clientToken) {
            this.clientToken = clientToken;
            return this;
        }
        public String getClientToken() {
            return this.clientToken;
        }

        public RunPipelineRequestBackfill setExpectedVersion(Integer expectedVersion) {
            this.expectedVersion = expectedVersion;
            return this;
        }
        public Integer getExpectedVersion() {
            return this.expectedVersion;
        }

        public RunPipelineRequestBackfill setKeyColumns(java.util.List<String> keyColumns) {
            this.keyColumns = keyColumns;
            return this;
        }
        public java.util.List<String> getKeyColumns() {
            return this.keyColumns;
        }

        public RunPipelineRequestBackfill setOnConflict(String onConflict) {
            this.onConflict = onConflict;
            return this;
        }
        public String getOnConflict() {
            return this.onConflict;
        }

    }

    public static class RunPipelineRequestOutput extends TeaModel {
        /**
         * <p>Specifies whether to write data to the destination dataset. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("dataset")
        public Boolean dataset;

        /**
         * <p>Specifies whether to return inline results in the response. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("inline")
        public Boolean inline;

        public static RunPipelineRequestOutput build(java.util.Map<String, ?> map) throws Exception {
            RunPipelineRequestOutput self = new RunPipelineRequestOutput();
            return TeaModel.build(map, self);
        }

        public RunPipelineRequestOutput setDataset(Boolean dataset) {
            this.dataset = dataset;
            return this;
        }
        public Boolean getDataset() {
            return this.dataset;
        }

        public RunPipelineRequestOutput setInline(Boolean inline) {
            this.inline = inline;
            return this;
        }
        public Boolean getInline() {
            return this.inline;
        }

    }

}
