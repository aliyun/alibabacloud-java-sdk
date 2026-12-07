// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSubStatusHistoryShrinkRequest extends TeaModel {
    /**
     * <p>The legacy authentication parameter. You do not need to provide an AccessKey ID in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>accessId</p>
     */
    @NameInMap("accessId")
    public String accessId;

    /**
     * <p>The legacy authentication parameter. You do not need to provide an AccessKey secret in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>accessKey</p>
     */
    @NameInMap("accessKey")
    public String accessKey;

    /**
     * <p>The legacy authentication parameter. You can omit this parameter because the current operation uses the request identity to access the job instance.</p>
     * 
     * <strong>example:</strong>
     * <p>BEARER_TOKEN</p>
     */
    @NameInMap("authType")
    public String authType;

    /**
     * <p>The extended query parameters. Use a JSON object in which both keys and values are strings. If you omit this parameter, an empty object is used.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("extendParams")
    public String extendParamsShrink;

    /**
     * <p>The MaxCompute service registration endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://service.cn-hangzhou.maxcompute.aliyun.com/api">https://service.cn-hangzhou.maxcompute.aliyun.com/api</a></p>
     */
    @NameInMap("h")
    public String h;

    /**
     * <p>The instance ID, which is obtained from the instance path parameter. You can omit this query parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>20261204000000000example</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The project name, which is obtained from the project path parameter. You can omit this query parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The list of subkeys used by the selected LogView data items. If you omit this parameter, an empty list is used.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("subkeys")
    public String subkeysShrink;

    /**
     * <p>The legacy authentication parameter. You do not need to provide a token in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>token</p>
     */
    @NameInMap("token")
    public String token;

    /**
     * <p>The legacy account identifier. You can omit this parameter because the current operation uses the request identity.</p>
     * 
     * <strong>example:</strong>
     * <p>yunKp</p>
     */
    @NameInMap("yunKp")
    public String yunKp;

    public static GetSubStatusHistoryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSubStatusHistoryShrinkRequest self = new GetSubStatusHistoryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetSubStatusHistoryShrinkRequest setAccessId(String accessId) {
        this.accessId = accessId;
        return this;
    }
    public String getAccessId() {
        return this.accessId;
    }

    public GetSubStatusHistoryShrinkRequest setAccessKey(String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    public String getAccessKey() {
        return this.accessKey;
    }

    public GetSubStatusHistoryShrinkRequest setAuthType(String authType) {
        this.authType = authType;
        return this;
    }
    public String getAuthType() {
        return this.authType;
    }

    public GetSubStatusHistoryShrinkRequest setExtendParamsShrink(String extendParamsShrink) {
        this.extendParamsShrink = extendParamsShrink;
        return this;
    }
    public String getExtendParamsShrink() {
        return this.extendParamsShrink;
    }

    public GetSubStatusHistoryShrinkRequest setH(String h) {
        this.h = h;
        return this;
    }
    public String getH() {
        return this.h;
    }

    public GetSubStatusHistoryShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetSubStatusHistoryShrinkRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public GetSubStatusHistoryShrinkRequest setSubkeysShrink(String subkeysShrink) {
        this.subkeysShrink = subkeysShrink;
        return this;
    }
    public String getSubkeysShrink() {
        return this.subkeysShrink;
    }

    public GetSubStatusHistoryShrinkRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public GetSubStatusHistoryShrinkRequest setYunKp(String yunKp) {
        this.yunKp = yunKp;
        return this;
    }
    public String getYunKp() {
        return this.yunKp;
    }

}
