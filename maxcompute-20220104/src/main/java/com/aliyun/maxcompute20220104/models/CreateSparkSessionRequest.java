// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateSparkSessionRequest extends TeaModel {
    /**
     * <p>The Livy server configuration used to match or create a Livy server. Both keys and values are strings.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
     */
    @NameInMap("livyConfig")
    public java.util.Map<String, String> livyConfig;

    /**
     * <p>The name of the Livy server to reuse. If omitted, the service matches a server from the pool and creates one if necessary.</p>
     * 
     * <strong>example:</strong>
     * <p>livy-demo</p>
     */
    @NameInMap("livyName")
    public String livyName;

    /**
     * <p>The name of the MaxCompute project where the Spark session is created.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The name of the MaxCompute compute quota used by the session. If a Livy server is specified, the quota must match the quota of the Livy server.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_quota</p>
     */
    @NameInMap("quotaNickName")
    public String quotaNickName;

    /**
     * <p>The Spark session configuration, passed as a Base64-encoded string of a JSON object. The example configures two executors.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJzcGFyay5leGVjdXRvci5pbnN0YW5jZXMiOiIyIn0=</p>
     */
    @NameInMap("sparkConfig")
    public String sparkConfig;

    public static CreateSparkSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSparkSessionRequest self = new CreateSparkSessionRequest();
        return TeaModel.build(map, self);
    }

    public CreateSparkSessionRequest setLivyConfig(java.util.Map<String, String> livyConfig) {
        this.livyConfig = livyConfig;
        return this;
    }
    public java.util.Map<String, String> getLivyConfig() {
        return this.livyConfig;
    }

    public CreateSparkSessionRequest setLivyName(String livyName) {
        this.livyName = livyName;
        return this;
    }
    public String getLivyName() {
        return this.livyName;
    }

    public CreateSparkSessionRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateSparkSessionRequest setQuotaNickName(String quotaNickName) {
        this.quotaNickName = quotaNickName;
        return this;
    }
    public String getQuotaNickName() {
        return this.quotaNickName;
    }

    public CreateSparkSessionRequest setSparkConfig(String sparkConfig) {
        this.sparkConfig = sparkConfig;
        return this;
    }
    public String getSparkConfig() {
        return this.sparkConfig;
    }

}
