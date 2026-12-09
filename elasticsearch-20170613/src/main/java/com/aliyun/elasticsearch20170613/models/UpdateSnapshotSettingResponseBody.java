// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class UpdateSnapshotSettingResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5FFD9ED4-C2EC-4E89-B22B-1ACB6FE1D****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     */
    @NameInMap("Result")
    public UpdateSnapshotSettingResponseBodyResult result;

    public static UpdateSnapshotSettingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSnapshotSettingResponseBody self = new UpdateSnapshotSettingResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSnapshotSettingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateSnapshotSettingResponseBody setResult(UpdateSnapshotSettingResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public UpdateSnapshotSettingResponseBodyResult getResult() {
        return this.result;
    }

    public static class UpdateSnapshotSettingResponseBodyResult extends TeaModel {
        /**
         * <p>Indicates whether automatic backup is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The list of indexes to back up.</p>
         */
        @NameInMap("indices")
        public java.util.List<String> indices;

        /**
         * <p>The start time for automatic backups.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 01 ? * * *</p>
         */
        @NameInMap("quartzRegex")
        public String quartzRegex;

        public static UpdateSnapshotSettingResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            UpdateSnapshotSettingResponseBodyResult self = new UpdateSnapshotSettingResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public UpdateSnapshotSettingResponseBodyResult setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public UpdateSnapshotSettingResponseBodyResult setIndices(java.util.List<String> indices) {
            this.indices = indices;
            return this;
        }
        public java.util.List<String> getIndices() {
            return this.indices;
        }

        public UpdateSnapshotSettingResponseBodyResult setQuartzRegex(String quartzRegex) {
            this.quartzRegex = quartzRegex;
            return this;
        }
        public String getQuartzRegex() {
            return this.quartzRegex;
        }

    }

}
