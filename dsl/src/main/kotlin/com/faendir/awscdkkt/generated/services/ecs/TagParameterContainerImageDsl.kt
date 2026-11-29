package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecr.IRepository
import software.amazon.awscdk.services.ecs.TagParameterContainerImage

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTagParameterContainerImage(repository: IRepository, initializer: @AwsCdkDsl TagParameterContainerImage.Builder.() -> Unit = {}): TagParameterContainerImage = TagParameterContainerImage.Builder.create(repository).apply(initializer).build()
