package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnAccessGrant
import software.amazon.awscdk.services.cloudwatch.CfnAccessGrantProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccessGrant(
  id: String,
  props: CfnAccessGrantProps,
  initializer: @AwsCdkDsl CfnAccessGrant.() -> Unit = {},
): CfnAccessGrant = CfnAccessGrant(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAccessGrant(id: String, initializer: @AwsCdkDsl CfnAccessGrant.Builder.() -> Unit = {}): CfnAccessGrant = CfnAccessGrant.Builder.create(this, id).apply(initializer).build()
