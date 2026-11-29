package com.faendir.awscdkkt.generated.services.macie

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.macie.CfnMember
import software.amazon.awscdk.services.macie.CfnMemberProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMember(
  id: String,
  props: CfnMemberProps,
  initializer: @AwsCdkDsl CfnMember.() -> Unit = {},
): CfnMember = CfnMember(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMember(id: String, initializer: @AwsCdkDsl CfnMember.Builder.() -> Unit = {}): CfnMember = CfnMember.Builder.create(this, id).apply(initializer).build()
