package com.faendir.awscdkkt.generated.services.ecr

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecr.CfnRepository
import software.amazon.awscdk.services.ecr.CfnRepositoryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRepository(id: String, initializer: @AwsCdkDsl CfnRepository.() -> Unit = {}): CfnRepository = CfnRepository(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRepository(
  id: String,
  props: CfnRepositoryProps,
  initializer: @AwsCdkDsl CfnRepository.() -> Unit = {},
): CfnRepository = CfnRepository(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRepository(id: String, initializer: @AwsCdkDsl CfnRepository.Builder.() -> Unit = {}): CfnRepository = CfnRepository.Builder.create(this, id).apply(initializer).build()
