// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateAnalyzerRequest extends TeaModel {
    /**
     * <p>The name of the Analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The configuration information of the Analyzer instance.</p>
     */
    @NameInMap("Configuration")
    public CreateAnalyzerRequestConfiguration configuration;

    /**
     * <p>The scan scope of the Analyzer. Valid values:</p>
     * <ul>
     * <li>Account: account</li>
     * <li>ResourceDirectory: resource directory</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Account</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>The type of the Analyzer. Valid values:</p>
     * <ul>
     * <li>ExternalAccess: external access</li>
     * <li>OverPrivileged: over-privileged access</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ExternalAccess</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateAnalyzerRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAnalyzerRequest self = new CreateAnalyzerRequest();
        return TeaModel.build(map, self);
    }

    public CreateAnalyzerRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public CreateAnalyzerRequest setConfiguration(CreateAnalyzerRequestConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public CreateAnalyzerRequestConfiguration getConfiguration() {
        return this.configuration;
    }

    public CreateAnalyzerRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public CreateAnalyzerRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration extends TeaModel {
        /**
         * <p>The dormant storage period. Default value: 90 days. Valid values: 1 to 365 days.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("UnusedAccessAge")
        public Integer unusedAccessAge;

        public static CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration self = new CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration setUnusedAccessAge(Integer unusedAccessAge) {
            this.unusedAccessAge = unusedAccessAge;
            return this;
        }
        public Integer getUnusedAccessAge() {
            return this.unusedAccessAge;
        }

    }

    public static class CreateAnalyzerRequestConfiguration extends TeaModel {
        /**
         * <p>The configuration information for the OverPrivileged type.</p>
         */
        @NameInMap("OverPrivilegedConfiguration")
        public CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration overPrivilegedConfiguration;

        public static CreateAnalyzerRequestConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateAnalyzerRequestConfiguration self = new CreateAnalyzerRequestConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateAnalyzerRequestConfiguration setOverPrivilegedConfiguration(CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration overPrivilegedConfiguration) {
            this.overPrivilegedConfiguration = overPrivilegedConfiguration;
            return this;
        }
        public CreateAnalyzerRequestConfigurationOverPrivilegedConfiguration getOverPrivilegedConfiguration() {
            return this.overPrivilegedConfiguration;
        }

    }

}
