// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateSessionManagedIdentityConfig extends TeaModel {
    /**
     * <p>OAuth resource credential settings for the managed identity, including M2M and user-delegated OAuth options and the user identity used for user-delegated flows.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;m2mOptions&quot;:{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D%7D">https://api.example.com&quot;}}}}</a></p>
     */
    @NameInMap("oauth")
    public CreateSessionManagedIdentityOAuthConfig oauth;

    /**
     * <p>Role settings for temporary credentials. Omitted or null uses the default settings.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;failStrategy&quot;:&quot;Block&quot;,&quot;domains&quot;:[&quot;*.aliyuncs.com&quot;]}</p>
     */
    @NameInMap("role")
    public CreateSessionManagedIdentityRoleConfig role;

    /**
     * <p>The workload identity name used to obtain temporary credentials.</p>
     * 
     * <strong>example:</strong>
     * <p>example-workload</p>
     */
    @NameInMap("workloadIdentityName")
    public String workloadIdentityName;

    public static CreateSessionManagedIdentityConfig build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionManagedIdentityConfig self = new CreateSessionManagedIdentityConfig();
        return TeaModel.build(map, self);
    }

    public CreateSessionManagedIdentityConfig setOauth(CreateSessionManagedIdentityOAuthConfig oauth) {
        this.oauth = oauth;
        return this;
    }
    public CreateSessionManagedIdentityOAuthConfig getOauth() {
        return this.oauth;
    }

    public CreateSessionManagedIdentityConfig setRole(CreateSessionManagedIdentityRoleConfig role) {
        this.role = role;
        return this;
    }
    public CreateSessionManagedIdentityRoleConfig getRole() {
        return this.role;
    }

    public CreateSessionManagedIdentityConfig setWorkloadIdentityName(String workloadIdentityName) {
        this.workloadIdentityName = workloadIdentityName;
        return this;
    }
    public String getWorkloadIdentityName() {
        return this.workloadIdentityName;
    }

}
