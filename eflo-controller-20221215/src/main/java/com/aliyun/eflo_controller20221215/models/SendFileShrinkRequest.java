// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class SendFileShrinkRequest extends TeaModel {
    /**
     * <p>The file content. The size of the file content cannot exceed 32 KB after Base64 encoding.</p>
     * <ul>
     * <li>If the ContentType parameter is set to PlainText, this field contains plain text.</li>
     * <li>If the ContentType parameter is set to Base64, this field contains Base64-encoded text.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>#!/bin/bash echo &quot;Current User is :&quot; echo $(ps | grep &quot;$$&quot; | awk &quot;{print $2}&quot;) -------- oss://bucketName/objectName</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The content type of the file. Valid values:</p>
     * <ul>
     * <li>PlainText: plain text.</li>
     * <li>Base64: Base64-encoded text.
     * Default value: PlainText.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PlainText</p>
     */
    @NameInMap("ContentType")
    public String contentType;

    /**
     * <p>The description. The description supports all character sets and can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a test file.</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The file group. This parameter takes effect only on Linux instances. Default value: root. The value can be up to 64 characters in length.
     * Note
     * When you use a different group, make sure that the group exists on the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("FileGroup")
    public String fileGroup;

    /**
     * <p>The file permissions. This parameter takes effect only on Linux instances. The setting method is the same as that of the chmod command.
     * Default value: 0644, which indicates that the owner has read and write permissions, and the group and others have read-only permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>0644</p>
     */
    @NameInMap("FileMode")
    public String fileMode;

    /**
     * <p>The file owner. This parameter takes effect only on Linux instances. Default value: root.</p>
     * 
     * <strong>example:</strong>
     * <p>root</p>
     */
    @NameInMap("FileOwner")
    public String fileOwner;

    /**
     * <p>The file name. The name supports all character sets and can be up to 255 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>file.txt</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The list of node IDs. The node IDs must belong to created Lingjun nodes. You can call the ListClusterNodes or ListFreeNodes operation to query the node IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("NodeIdList")
    public String nodeIdListShrink;

    /**
     * <p>Specifies whether to overwrite the file if a file with the same name already exists in the target directory. Valid values:</p>
     * <ul>
     * <li>true: Overwrites the file.</li>
     * <li>false: Does not overwrite the file.
     * Default value: false.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Overwrite")
    public Boolean overwrite;

    /**
     * <p>The target folder on the Lingjun nodes to which the file is delivered. If the folder does not exist, automatic creation is performed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/home</p>
     */
    @NameInMap("TargetDir")
    public String targetDir;

    /**
     * <p>The timeout period for delivering the file. Unit: seconds.</p>
     * <ul>
     * <li>A timeout occurs if the file cannot be delivered due to process issues, missing modules, or a missing Cloud Assistant Agent.</li>
     * <li>If the specified timeout period is less than 10 seconds, the system automatically sets it to 10 seconds to ensure successful delivery.
     * Default value: 60.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>600</p>
     */
    @NameInMap("Timeout")
    public Integer timeout;

    public static SendFileShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SendFileShrinkRequest self = new SendFileShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SendFileShrinkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SendFileShrinkRequest setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public SendFileShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public SendFileShrinkRequest setFileGroup(String fileGroup) {
        this.fileGroup = fileGroup;
        return this;
    }
    public String getFileGroup() {
        return this.fileGroup;
    }

    public SendFileShrinkRequest setFileMode(String fileMode) {
        this.fileMode = fileMode;
        return this;
    }
    public String getFileMode() {
        return this.fileMode;
    }

    public SendFileShrinkRequest setFileOwner(String fileOwner) {
        this.fileOwner = fileOwner;
        return this;
    }
    public String getFileOwner() {
        return this.fileOwner;
    }

    public SendFileShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SendFileShrinkRequest setNodeIdListShrink(String nodeIdListShrink) {
        this.nodeIdListShrink = nodeIdListShrink;
        return this;
    }
    public String getNodeIdListShrink() {
        return this.nodeIdListShrink;
    }

    public SendFileShrinkRequest setOverwrite(Boolean overwrite) {
        this.overwrite = overwrite;
        return this;
    }
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    public SendFileShrinkRequest setTargetDir(String targetDir) {
        this.targetDir = targetDir;
        return this;
    }
    public String getTargetDir() {
        return this.targetDir;
    }

    public SendFileShrinkRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }
    public Integer getTimeout() {
        return this.timeout;
    }

}
