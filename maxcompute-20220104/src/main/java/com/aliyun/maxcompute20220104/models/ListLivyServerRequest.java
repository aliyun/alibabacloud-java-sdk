// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListLivyServerRequest extends TeaModel {
    /**
     * <p>The image type used to filter Livy servers. Valid values: 7u and 8u.</p>
     * 
     * <strong>example:</strong>
     * <p>8u</p>
     */
    @NameInMap("imageType")
    public String imageType;

    /**
     * <p>The configuration used to filter Livy servers. Pass a JSON object string where both keys and values are strings. The system performs an exact match based on the complete configuration. The order of keys does not affect the result.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
     */
    @NameInMap("livyConfig")
    public String livyConfig;

    /**
     * <p>The name of the MaxCompute project used to filter Livy servers. The system performs an exact match based on the project name.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The name of the MaxCompute compute quota used to filter Livy servers. The system performs an exact match based on the quota name.</p>
     * 
     * <strong>example:</strong>
     * <p>spark_demo_quota</p>
     */
    @NameInMap("quotaNickName")
    public String quotaNickName;

    /**
     * <p>The status used to filter Livy servers. Valid values: Waiting, Starting, Running, Restarting, Terminating, Terminated, and Failed. If you do not specify this parameter, the results are not filtered by status.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    public static ListLivyServerRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLivyServerRequest self = new ListLivyServerRequest();
        return TeaModel.build(map, self);
    }

    public ListLivyServerRequest setImageType(String imageType) {
        this.imageType = imageType;
        return this;
    }
    public String getImageType() {
        return this.imageType;
    }

    public ListLivyServerRequest setLivyConfig(String livyConfig) {
        this.livyConfig = livyConfig;
        return this;
    }
    public String getLivyConfig() {
        return this.livyConfig;
    }

    public ListLivyServerRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListLivyServerRequest setQuotaNickName(String quotaNickName) {
        this.quotaNickName = quotaNickName;
        return this;
    }
    public String getQuotaNickName() {
        return this.quotaNickName;
    }

    public ListLivyServerRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
