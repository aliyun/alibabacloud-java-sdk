// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateManagedCollectorResponseBody extends TeaModel {
    /**
     * <p>托管 Collector 实例标识。创建接口返回该值；查询、修改和删除时使用同一实例标识。</p>
     * 
     * <strong>example:</strong>
     * <p>mc-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("collectorId")
    public String collectorId;

    /**
     * <p>本次请求的唯一标识，用于定位服务端请求和排查问题。</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>实例修订号，表示管控已受理的实例变更修订。修改时将查询得到的当前值传入 expectedVersion。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Long revision;

    /**
     * <p>实例状态：Creating（创建中）、Running（运行中）、Updating（更新中）、Failed（失败）、Deleting（删除中）、Deleted（已删除）。操作受理后的状态不代表异步部署或清理已经完成。</p>
     * 
     * <strong>example:</strong>
     * <p>Updating</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>管控预检结果；仅 dryRun 请求返回，不启动 Collector。</p>
     */
    @NameInMap("validation")
    public UpdateManagedCollectorResponseBodyValidation validation;

    public static UpdateManagedCollectorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateManagedCollectorResponseBody self = new UpdateManagedCollectorResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateManagedCollectorResponseBody setCollectorId(String collectorId) {
        this.collectorId = collectorId;
        return this;
    }
    public String getCollectorId() {
        return this.collectorId;
    }

    public UpdateManagedCollectorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateManagedCollectorResponseBody setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public UpdateManagedCollectorResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdateManagedCollectorResponseBody setValidation(UpdateManagedCollectorResponseBodyValidation validation) {
        this.validation = validation;
        return this;
    }
    public UpdateManagedCollectorResponseBodyValidation getValidation() {
        return this.validation;
    }

    public static class UpdateManagedCollectorResponseBodyValidation extends TeaModel {
        /**
         * <p>本次变更是否涉及私网接收协议的监听调整。true 表示需要调整，false 表示不需要。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("listenersChange")
        public Boolean listenersChange;

        /**
         * <p>本次变更是否涉及工作负载替换。true 表示需要替换，false 表示不需要。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("podReplacement")
        public Boolean podReplacement;

        /**
         * <p>本次管控预检是否通过。true 表示通过；预检不启动 Collector，也不替代目标开源版本运行后的配置兼容性验证。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("valid")
        public Boolean valid;

        public static UpdateManagedCollectorResponseBodyValidation build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedCollectorResponseBodyValidation self = new UpdateManagedCollectorResponseBodyValidation();
            return TeaModel.build(map, self);
        }

        public UpdateManagedCollectorResponseBodyValidation setListenersChange(Boolean listenersChange) {
            this.listenersChange = listenersChange;
            return this;
        }
        public Boolean getListenersChange() {
            return this.listenersChange;
        }

        public UpdateManagedCollectorResponseBodyValidation setPodReplacement(Boolean podReplacement) {
            this.podReplacement = podReplacement;
            return this;
        }
        public Boolean getPodReplacement() {
            return this.podReplacement;
        }

        public UpdateManagedCollectorResponseBodyValidation setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

}
