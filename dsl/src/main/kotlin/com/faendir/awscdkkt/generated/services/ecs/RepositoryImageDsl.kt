package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.RepositoryImage

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRepositoryImage(imageName: String, initializer: @AwsCdkDsl RepositoryImage.Builder.() -> Unit = {}): RepositoryImage = RepositoryImage.Builder.create(imageName).apply(initializer).build()
