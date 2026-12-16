// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateIdentifyCredentialShrinkRequest extends TeaModel {
    /**
     * <p>Required when creating an identity credential. You must specify <code>UserId</code> (the DataWorks user ID of the target user), <code>UserType</code>, and <code>DataSource</code>. In <code>DataSource</code>, <code>Type</code>, <code>Role</code>, <code>UserName</code>, <code>Password</code>, and <code>InstanceId</code> are required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;UserId&quot;: &quot;1234567890123456&quot;,
     *   &quot;UserType&quot;: &quot;SubAccount&quot;,
     *   &quot;DataSource&quot;: {
     *     &quot;Type&quot;: &quot;starrocks&quot;,
     *     &quot;Role&quot;: &quot;RegularUser&quot;,
     *     &quot;UserName&quot;: &quot;example_user&quot;,
     *     &quot;Password&quot;: &quot;Example-Password-123!&quot;,
     *     &quot;InstanceId&quot;: &quot;710000000001&quot;
     *   }
     * }</p>
     */
    @NameInMap("IdentifyCredential")
    public String identifyCredentialShrink;

    public static CreateIdentifyCredentialShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateIdentifyCredentialShrinkRequest self = new CreateIdentifyCredentialShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateIdentifyCredentialShrinkRequest setIdentifyCredentialShrink(String identifyCredentialShrink) {
        this.identifyCredentialShrink = identifyCredentialShrink;
        return this;
    }
    public String getIdentifyCredentialShrink() {
        return this.identifyCredentialShrink;
    }

}
