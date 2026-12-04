// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateLivyServerRequest extends TeaModel {
    /**
     * <p>The runtime configuration of the Livy server. Both keys and values are strings.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, String> config;

    /**
     * <p>The name of the Livy server. The name must be unique within the same user and can contain letters, digits, underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>livy-demo</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The name of the MaxCompute project to which the Livy server belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The name of the MaxCompute compute quota used by the Livy server.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_quota</p>
     */
    @NameInMap("quotaNickName")
    public String quotaNickName;

    public static CreateLivyServerRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLivyServerRequest self = new CreateLivyServerRequest();
        return TeaModel.build(map, self);
    }

    public CreateLivyServerRequest setConfig(java.util.Map<String, String> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    public CreateLivyServerRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateLivyServerRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateLivyServerRequest setQuotaNickName(String quotaNickName) {
        this.quotaNickName = quotaNickName;
        return this;
    }
    public String getQuotaNickName() {
        return this.quotaNickName;
    }

}
