// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateLoggingRequest extends TeaModel {
    /**
     * <p>The list of service log configurations.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("loggingDetails")
    public java.util.List<CreateLoggingRequestLoggingDetails> loggingDetails;

    /**
     * <p>The name of the project to which service logs are saved.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-project</p>
     */
    @NameInMap("loggingProject")
    public String loggingProject;

    public static CreateLoggingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLoggingRequest self = new CreateLoggingRequest();
        return TeaModel.build(map, self);
    }

    public CreateLoggingRequest setLoggingDetails(java.util.List<CreateLoggingRequestLoggingDetails> loggingDetails) {
        this.loggingDetails = loggingDetails;
        return this;
    }
    public java.util.List<CreateLoggingRequestLoggingDetails> getLoggingDetails() {
        return this.loggingDetails;
    }

    public CreateLoggingRequest setLoggingProject(String loggingProject) {
        this.loggingProject = loggingProject;
        return this;
    }
    public String getLoggingProject() {
        return this.loggingProject;
    }

    public static class CreateLoggingRequestLoggingDetails extends TeaModel {
        /**
         * <p>The name of the Logstore to which this type of service log is saved.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The type of the service log. Valid values:</p>
         * <ul>
         * <li>consumergroup_log: consumer group latency log</li>
         * <li>logtail_alarm: consumer group latency log</li>
         * <li>operation_log: Operation logs</li>
         * <li>logtail_profile: Logtail collection log</li>
         * <li>metering: metering log</li>
         * <li>logtail_status: Logtail status log</li>
         * <li>scheduled_sql_alert: Scheduled SQL job operational log</li>
         * <li>etl_alert: data transformation job operational log</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>consumergroup_log</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateLoggingRequestLoggingDetails build(java.util.Map<String, ?> map) throws Exception {
            CreateLoggingRequestLoggingDetails self = new CreateLoggingRequestLoggingDetails();
            return TeaModel.build(map, self);
        }

        public CreateLoggingRequestLoggingDetails setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public CreateLoggingRequestLoggingDetails setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
