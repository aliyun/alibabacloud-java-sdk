// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateBatchRequest extends TeaModel {
    /**
     * <p>The list of processing templates.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Actions")
    public java.util.List<CreateBatchRequestActions> actions;

    /**
     * <p>The input datasource config.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Input")
    public Input input;

    /**
     * <p>The notification recipient. Multiple message middleware services are supported. For details about the asynchronous notification message format, select one of the following methods to accept messages. The usage methods are as follows:</p>
     * <p>Activate and integrate the EventBridge event bus service in the same region as Intelligent Media Management (IMM) to obtain node information notifications promptly. For more information, see IMM events.
     * Activate Message Service (MNS) in the same region as IMM and configure a subscribe relationship.</p>
     */
    @NameInMap("Notification")
    public CreateBatchRequestNotification notification;

    /**
     * <p>The name of the project. For information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The service role that grants IMM the permissions to access other cloud resources, such as OSS. Default value: AliyunIMMBatchTriggerRole.</p>
     * <p>To use a custom service role, you can create a standard service role in the Resource Access Management (RAM) console and grant permissions to the role. For more information, see <a href="https://help.aliyun.com/document_detail/116800.html">Create a standard service role</a> and <a href="https://help.aliyun.com/document_detail/116147.html">Grant permissions to the role</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AliyunIMMBatchTriggerRole</p>
     */
    @NameInMap("ServiceRole")
    public String serviceRole;

    /**
     * <p>The custom tags used to search and filter asynchronous tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;: &quot;val&quot;}</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, ?> tags;

    public static CreateBatchRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBatchRequest self = new CreateBatchRequest();
        return TeaModel.build(map, self);
    }

    public CreateBatchRequest setActions(java.util.List<CreateBatchRequestActions> actions) {
        this.actions = actions;
        return this;
    }
    public java.util.List<CreateBatchRequestActions> getActions() {
        return this.actions;
    }

    public CreateBatchRequest setInput(Input input) {
        this.input = input;
        return this;
    }
    public Input getInput() {
        return this.input;
    }

    public CreateBatchRequest setNotification(CreateBatchRequestNotification notification) {
        this.notification = notification;
        return this;
    }
    public CreateBatchRequestNotification getNotification() {
        return this.notification;
    }

    public CreateBatchRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateBatchRequest setServiceRole(String serviceRole) {
        this.serviceRole = serviceRole;
        return this;
    }
    public String getServiceRole() {
        return this.serviceRole;
    }

    public CreateBatchRequest setTags(java.util.Map<String, ?> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public static class CreateBatchRequestActions extends TeaModel {
        /**
         * <p>The configuration of the fast-fail execution policy.</p>
         */
        @NameInMap("FastFailPolicy")
        public FastFailPolicy fastFailPolicy;

        /**
         * <p>The name of the template.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>doc/convert</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of template parameters.</p>
         */
        @NameInMap("Parameters")
        public java.util.List<String> parameters;

        public static CreateBatchRequestActions build(java.util.Map<String, ?> map) throws Exception {
            CreateBatchRequestActions self = new CreateBatchRequestActions();
            return TeaModel.build(map, self);
        }

        public CreateBatchRequestActions setFastFailPolicy(FastFailPolicy fastFailPolicy) {
            this.fastFailPolicy = fastFailPolicy;
            return this;
        }
        public FastFailPolicy getFastFailPolicy() {
            return this.fastFailPolicy;
        }

        public CreateBatchRequestActions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateBatchRequestActions setParameters(java.util.List<String> parameters) {
            this.parameters = parameters;
            return this;
        }
        public java.util.List<String> getParameters() {
            return this.parameters;
        }

    }

    public static class CreateBatchRequestNotification extends TeaModel {
        /**
         * <p>The MNS notification parameter object.</p>
         */
        @NameInMap("MNS")
        public MNS MNS;

        public static CreateBatchRequestNotification build(java.util.Map<String, ?> map) throws Exception {
            CreateBatchRequestNotification self = new CreateBatchRequestNotification();
            return TeaModel.build(map, self);
        }

        public CreateBatchRequestNotification setMNS(MNS MNS) {
            this.MNS = MNS;
            return this;
        }
        public MNS getMNS() {
            return this.MNS;
        }

    }

}
