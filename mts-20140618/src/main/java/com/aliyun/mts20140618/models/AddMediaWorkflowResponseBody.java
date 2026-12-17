// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class AddMediaWorkflowResponseBody extends TeaModel {
    /**
     * <p>The detailed information of the media workflow.</p>
     */
    @NameInMap("MediaWorkflow")
    public AddMediaWorkflowResponseBodyMediaWorkflow mediaWorkflow;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F1D21261-ADB9-406A-1234-491382139D59</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static AddMediaWorkflowResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddMediaWorkflowResponseBody self = new AddMediaWorkflowResponseBody();
        return TeaModel.build(map, self);
    }

    public AddMediaWorkflowResponseBody setMediaWorkflow(AddMediaWorkflowResponseBodyMediaWorkflow mediaWorkflow) {
        this.mediaWorkflow = mediaWorkflow;
        return this;
    }
    public AddMediaWorkflowResponseBodyMediaWorkflow getMediaWorkflow() {
        return this.mediaWorkflow;
    }

    public AddMediaWorkflowResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class AddMediaWorkflowResponseBodyMediaWorkflow extends TeaModel {
        /**
         * <p>The creation time. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>016-04-01T05:29:37Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The ID of the media workflow. We recommend that you save this ID for subsequent operations on the workflow.</p>
         * 
         * <strong>example:</strong>
         * <p>e00732b977da427d9177a4deb1aa****</p>
         */
        @NameInMap("MediaWorkflowId")
        public String mediaWorkflowId;

        /**
         * <p>The name of the media workflow.</p>
         * 
         * <strong>example:</strong>
         * <p>mediaworkflow-example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The state of the media workflow. A newly created workflow is in the <strong>Active</strong> state by default.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The topology of the media workflow. The value is a JSON object that includes the activity list and activity dependencies.</p>
         */
        @NameInMap("Topology")
        public String topology;

        /**
         * <p>The trigger mode. Valid values:</p>
         * <ul>
         * <li><p><strong>OssAutoTrigger</strong>: automatically triggered.</p>
         * </li>
         * <li><p><strong>NotInAuto</strong>: not automatically triggered.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OssAutoTrigger</p>
         */
        @NameInMap("TriggerMode")
        public String triggerMode;

        public static AddMediaWorkflowResponseBodyMediaWorkflow build(java.util.Map<String, ?> map) throws Exception {
            AddMediaWorkflowResponseBodyMediaWorkflow self = new AddMediaWorkflowResponseBodyMediaWorkflow();
            return TeaModel.build(map, self);
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setMediaWorkflowId(String mediaWorkflowId) {
            this.mediaWorkflowId = mediaWorkflowId;
            return this;
        }
        public String getMediaWorkflowId() {
            return this.mediaWorkflowId;
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setTopology(String topology) {
            this.topology = topology;
            return this;
        }
        public String getTopology() {
            return this.topology;
        }

        public AddMediaWorkflowResponseBodyMediaWorkflow setTriggerMode(String triggerMode) {
            this.triggerMode = triggerMode;
            return this;
        }
        public String getTriggerMode() {
            return this.triggerMode;
        }

    }

}
