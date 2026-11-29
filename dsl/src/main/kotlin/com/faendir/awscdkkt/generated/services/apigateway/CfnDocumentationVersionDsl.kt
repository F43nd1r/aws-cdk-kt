package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnDocumentationVersion
import software.amazon.awscdk.services.apigateway.CfnDocumentationVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDocumentationVersion(
  id: String,
  props: CfnDocumentationVersionProps,
  initializer: @AwsCdkDsl CfnDocumentationVersion.() -> Unit = {},
): CfnDocumentationVersion = CfnDocumentationVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDocumentationVersion(id: String, initializer: @AwsCdkDsl CfnDocumentationVersion.Builder.() -> Unit = {}): CfnDocumentationVersion = CfnDocumentationVersion.Builder.create(this, id).apply(initializer).build()
