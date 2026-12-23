// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateTriggerRequest extends TeaModel {
    /**
     * <p>The list of processing templates.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Actions")
    public java.util.List<CreateTriggerRequestActions> actions;

    /**
     * <p>The input datasource config.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Input")
    public Input input;

    /**
     * <p>The Notification Recipient. Multiple message middleware services are supported. For details about the message format, see Asynchronous notification message format. Select one of the following methods to accept messages:</p>
     * <p>Activate and integrate the EventBridge event bus service in the same region as Intelligent Media Management (IMM) to promptly obtain node information notifications. For more information, see IMM events. Activate Message Service (MNS) in the same region as IMM and subscribe.</p>
     */
    @NameInMap("Notification")
    public CreateTriggerRequestNotification notification;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The service role that grants IMM the permissions to access other cloud resources such as OSS. Default value: AliyunIMMBatchTriggerRole.</p>
     * <p>To use a custom service role, you can create a standard service role in the Resource Access Management (RAM) console and grant permissions to the role. For more information, see <a href="https://help.aliyun.com/document_detail/116800.html">Create a standard service role</a> and <a href="https://help.aliyun.com/document_detail/116147.html">Grant permissions to a RAM role</a>.</p>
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
     * <p>{&quot;key&quot;:&quot;val&quot;}</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, ?> tags;

    public static CreateTriggerRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTriggerRequest self = new CreateTriggerRequest();
        return TeaModel.build(map, self);
    }

    public CreateTriggerRequest setActions(java.util.List<CreateTriggerRequestActions> actions) {
        this.actions = actions;
        return this;
    }
    public java.util.List<CreateTriggerRequestActions> getActions() {
        return this.actions;
    }

    public CreateTriggerRequest setInput(Input input) {
        this.input = input;
        return this;
    }
    public Input getInput() {
        return this.input;
    }

    public CreateTriggerRequest setNotification(CreateTriggerRequestNotification notification) {
        this.notification = notification;
        return this;
    }
    public CreateTriggerRequestNotification getNotification() {
        return this.notification;
    }

    public CreateTriggerRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateTriggerRequest setServiceRole(String serviceRole) {
        this.serviceRole = serviceRole;
        return this;
    }
    public String getServiceRole() {
        return this.serviceRole;
    }

    public CreateTriggerRequest setTags(java.util.Map<String, ?> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public static class CreateTriggerRequestActions extends TeaModel {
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

        public static CreateTriggerRequestActions build(java.util.Map<String, ?> map) throws Exception {
            CreateTriggerRequestActions self = new CreateTriggerRequestActions();
            return TeaModel.build(map, self);
        }

        public CreateTriggerRequestActions setFastFailPolicy(FastFailPolicy fastFailPolicy) {
            this.fastFailPolicy = fastFailPolicy;
            return this;
        }
        public FastFailPolicy getFastFailPolicy() {
            return this.fastFailPolicy;
        }

        public CreateTriggerRequestActions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateTriggerRequestActions setParameters(java.util.List<String> parameters) {
            this.parameters = parameters;
            return this;
        }
        public java.util.List<String> getParameters() {
            return this.parameters;
        }

    }

    public static class CreateTriggerRequestNotification extends TeaModel {
        /**
         * <p>The MNS notification parameter object.</p>
         */
        @NameInMap("MNS")
        public MNS MNS;

        public static CreateTriggerRequestNotification build(java.util.Map<String, ?> map) throws Exception {
            CreateTriggerRequestNotification self = new CreateTriggerRequestNotification();
            return TeaModel.build(map, self);
        }

        public CreateTriggerRequestNotification setMNS(MNS MNS) {
            this.MNS = MNS;
            return this;
        }
        public MNS getMNS() {
            return this.MNS;
        }

    }

}
