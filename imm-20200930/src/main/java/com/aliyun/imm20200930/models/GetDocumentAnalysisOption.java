// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class GetDocumentAnalysisOption extends TeaModel {
    @NameInMap("ChapterSummary")
    public Boolean chapterSummary;

    @NameInMap("ChapterSummaryOption")
    public DocumentChapterSummarizeOption chapterSummaryOption;

    @NameInMap("Images")
    public Boolean images;

    @NameInMap("Keyword")
    public Boolean keyword;

    @NameInMap("Layouts")
    public Boolean layouts;

    @NameInMap("Narrator")
    public Boolean narrator;

    @NameInMap("Question")
    public Boolean question;

    @NameInMap("Summary")
    public Boolean summary;

    public static GetDocumentAnalysisOption build(java.util.Map<String, ?> map) throws Exception {
        GetDocumentAnalysisOption self = new GetDocumentAnalysisOption();
        return TeaModel.build(map, self);
    }

    public GetDocumentAnalysisOption setChapterSummary(Boolean chapterSummary) {
        this.chapterSummary = chapterSummary;
        return this;
    }
    public Boolean getChapterSummary() {
        return this.chapterSummary;
    }

    public GetDocumentAnalysisOption setChapterSummaryOption(DocumentChapterSummarizeOption chapterSummaryOption) {
        this.chapterSummaryOption = chapterSummaryOption;
        return this;
    }
    public DocumentChapterSummarizeOption getChapterSummaryOption() {
        return this.chapterSummaryOption;
    }

    public GetDocumentAnalysisOption setImages(Boolean images) {
        this.images = images;
        return this;
    }
    public Boolean getImages() {
        return this.images;
    }

    public GetDocumentAnalysisOption setKeyword(Boolean keyword) {
        this.keyword = keyword;
        return this;
    }
    public Boolean getKeyword() {
        return this.keyword;
    }

    public GetDocumentAnalysisOption setLayouts(Boolean layouts) {
        this.layouts = layouts;
        return this;
    }
    public Boolean getLayouts() {
        return this.layouts;
    }

    public GetDocumentAnalysisOption setNarrator(Boolean narrator) {
        this.narrator = narrator;
        return this;
    }
    public Boolean getNarrator() {
        return this.narrator;
    }

    public GetDocumentAnalysisOption setQuestion(Boolean question) {
        this.question = question;
        return this;
    }
    public Boolean getQuestion() {
        return this.question;
    }

    public GetDocumentAnalysisOption setSummary(Boolean summary) {
        this.summary = summary;
        return this;
    }
    public Boolean getSummary() {
        return this.summary;
    }

}
