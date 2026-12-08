// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribeExecutePlaybooksRequest extends TeaModel {
    /**
     * <p>The entity types of the playbook input parameters. To query multiple entity types, separate them with commas. Valid values:</p>
     * <ul>
     * <li><strong>ip</strong>: IP entity.</li>
     * <li><strong>file</strong>: File entity.</li>
     * <li><strong>process</strong>: Process entity.</li>
     * <li><strong>incident</strong>: Incident entity.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ip,file,process,host</p>
     */
    @NameInMap("InputMode")
    public String inputMode;

    /**
     * <p>The language of the request and response. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The input parameter type of the playbook. Valid values:</p>
     * <ul>
     * <li><strong>template-ip</strong>: IP request template.</li>
     * <li><strong>template-file</strong>: File request template.</li>
     * <li><strong>template-process</strong>: Process request template.</li>
     * <li><strong>custom</strong>: Custom parameter.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ParamType")
    public String paramType;

    /**
     * <p>The name of the playbook. Fuzzy search is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_test</p>
     */
    @NameInMap("PlaybookName")
    public String playbookName;

    /**
     * <p>The UUID of the playbook.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribePlaybooks~~">DescribePlaybooks</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>f916b93e-e814-459f-9662-xxxxxx</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeExecutePlaybooksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeExecutePlaybooksRequest self = new DescribeExecutePlaybooksRequest();
        return TeaModel.build(map, self);
    }

    public DescribeExecutePlaybooksRequest setInputMode(String inputMode) {
        this.inputMode = inputMode;
        return this;
    }
    public String getInputMode() {
        return this.inputMode;
    }

    public DescribeExecutePlaybooksRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeExecutePlaybooksRequest setParamType(String paramType) {
        this.paramType = paramType;
        return this;
    }
    public String getParamType() {
        return this.paramType;
    }

    public DescribeExecutePlaybooksRequest setPlaybookName(String playbookName) {
        this.playbookName = playbookName;
        return this;
    }
    public String getPlaybookName() {
        return this.playbookName;
    }

    public DescribeExecutePlaybooksRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
