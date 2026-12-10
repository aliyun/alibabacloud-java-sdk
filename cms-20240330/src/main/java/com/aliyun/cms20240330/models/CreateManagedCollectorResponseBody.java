// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateManagedCollectorResponseBody extends TeaModel {
    /**
     * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
     * 
     * <strong>example:</strong>
     * <p>mc-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("collectorId")
    public String collectorId;

    /**
     * <p>The unique identifier of the request. This ID is used to locate server-side requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The revision number of the instance, which indicates the instance change revision accepted by the control plane. When you update the instance, pass the current value obtained from the query operation to expectedVersion.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Long revision;

    /**
     * <p>Instance status of the instance. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. Instance status after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>Creating</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The control plane dry run result. This parameter is returned only for dry run requests and does not start the Collector.</p>
     */
    @NameInMap("validation")
    public CreateManagedCollectorResponseBodyValidation validation;

    public static CreateManagedCollectorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateManagedCollectorResponseBody self = new CreateManagedCollectorResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateManagedCollectorResponseBody setCollectorId(String collectorId) {
        this.collectorId = collectorId;
        return this;
    }
    public String getCollectorId() {
        return this.collectorId;
    }

    public CreateManagedCollectorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateManagedCollectorResponseBody setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public CreateManagedCollectorResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CreateManagedCollectorResponseBody setValidation(CreateManagedCollectorResponseBodyValidation validation) {
        this.validation = validation;
        return this;
    }
    public CreateManagedCollectorResponseBodyValidation getValidation() {
        return this.validation;
    }

    public static class CreateManagedCollectorResponseBodyValidation extends TeaModel {
        /**
         * <p>Indicates whether this change involves listener adjustments for the private network receiver protocols. Valid values:</p>
         * <ul>
         * <li>true: Adjustment is required.</li>
         * <li>false: Adjustment is not required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("listenersChange")
        public Boolean listenersChange;

        /**
         * <p>Indicates whether this change involves workload replacement. Valid values:</p>
         * <ul>
         * <li>true: Replacement is required.</li>
         * <li>false: Replacement is not required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("podReplacement")
        public Boolean podReplacement;

        /**
         * <p>Indicates whether the control plane dry run is passed. A value of true indicates that the dry run is passed. The dry run does not start the Collector and does not replace the configuration compatibility verification after the target open source version is run.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("valid")
        public Boolean valid;

        public static CreateManagedCollectorResponseBodyValidation build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedCollectorResponseBodyValidation self = new CreateManagedCollectorResponseBodyValidation();
            return TeaModel.build(map, self);
        }

        public CreateManagedCollectorResponseBodyValidation setListenersChange(Boolean listenersChange) {
            this.listenersChange = listenersChange;
            return this;
        }
        public Boolean getListenersChange() {
            return this.listenersChange;
        }

        public CreateManagedCollectorResponseBodyValidation setPodReplacement(Boolean podReplacement) {
            this.podReplacement = podReplacement;
            return this;
        }
        public Boolean getPodReplacement() {
            return this.podReplacement;
        }

        public CreateManagedCollectorResponseBodyValidation setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

}
